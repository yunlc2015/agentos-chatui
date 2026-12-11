package com.yunlc.agentos.chatui.impl;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vladsch.flexmark.html.HtmlRenderer;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Document;
import com.vladsch.flexmark.util.data.MutableDataSet;

/**
 * MessageHandler
 * description: 消息处理程序
 */
@Component
public class MessageHandler {
    
    private static Logger log = LoggerFactory.getLogger(MessageHandler.class);
    
    @Autowired
    private ObjectMapper jsonMapper;

    private WebSocketSession agentSession;

    // 用于存储WebSocket会话
    private final Map<String, WebSocketSession> userSessionMap = new ConcurrentHashMap<>();

    public void setAgentSession(WebSocketSession session) {
        this.agentSession = session;
    }

    public void closeAgentSession(WebSocketSession session, CloseStatus status) {
        this.agentSession = null;
    }

    public void addUserSession(WebSocketSession session) {
        String clientId = (String)session.getAttributes().get("wsClientId");
        if (clientId == null || clientId.isEmpty()) {
            clientId = session.getId();
        }
        this.userSessionMap.put(clientId, session);

        if (agentSession != null) {
            // 封装获取历史消息，
            Map<String, String> reqData = new HashMap<>();
            reqData.put("clientId", clientId);
            reqData.put("action", "getMessageList");
            reqData.put("content", "2");
            try {
                agentSession.sendMessage(new TextMessage(jsonMapper.writeValueAsString(reqData)));
            } catch (IOException e) {
                log.error("发送消息失败", e);
            }
        }
    }

    public void closeUserSession(WebSocketSession session, CloseStatus status) {
        String clientId = (String)session.getAttributes().get("wsClientId");
        if (clientId == null || clientId.isEmpty()) {
            clientId = session.getId();
        }
        this.userSessionMap.remove(clientId);
    }

    public void handleAgentMessage(WebSocketSession session, String message) {
        String clientId = null;
        String action = null;
        int code = -1;
        Map<String, Object> respData = null;
        try {
            respData = (Map)jsonMapper.readValue(message, Map.class);
            clientId = respData.get("clientId").toString();
            action = respData.get("action").toString();
            code = Integer.parseInt(respData.get("code").toString());
        } catch (IOException ex) {
            log.error("智能体回复内容格式错误（不是JSON）", ex);
            return;
        }

        if (clientId == null || clientId.isEmpty()) {
            log.error("智能体响应无ClientId，无法发送给用户。");
            return;
        }
        if (code != 0) {
            log.error("出现错误。{}", respData.get("content"));
            return;
        }

        if (!userSessionMap.containsKey(clientId)) {
            log.error("未找到用户会话，无法发送。");
            return;
        }

        if (action.equalsIgnoreCase("chat")) {
            String content = respData.get("content").toString();
            if (content.toString().isEmpty()) {
                log.warn("回复内容为空，不发送。");
                return;
            } else { 
                try {
                    String htmlText = mdToHtml(content.toString());
                    String msg = createMessage("assistant", htmlText);
                    userSessionMap.get(clientId).sendMessage(new TextMessage(msg));
                } catch (IOException e) {
                    log.error("发送消息失败", e);
                }
            }
        } else if (action.equalsIgnoreCase("getMessageList")) {
            List<Map<String, Object>> msgList = (List)respData.get("list");
            if (msgList.isEmpty()) {
                log.warn("无历史消息，不发送。");
                return;
            } else {
                for (Map<String, Object> item : msgList) {
                    try {
                        String mdText = item.get("content").toString();
                        String htmlText = mdToHtml(mdText);

                        String msg = createMessage(item.get("role").toString(), htmlText);
                        userSessionMap.get(clientId).sendMessage(new TextMessage(msg));
                    } catch (IOException e) {
                        log.error("发送消息失败", e);
                    }
                }
            }
        }
    }

    public String createMessage(String role, String content) throws IOException {
        Map<String, String> dataMap = new HashMap<>();
        dataMap.put("role", role);
        dataMap.put("content", content);
        return jsonMapper.writeValueAsString(dataMap);
    }

    public String mdToHtml(String mdText) {
        MutableDataSet options = new MutableDataSet();
        Parser parser = Parser.builder(options).build();
        HtmlRenderer renderer = HtmlRenderer.builder(options).build();

        Document document = parser.parse(mdText);
        return renderer.render(document);
    }

    public void handleUserMessage(WebSocketSession session, String message) {
        
        if (agentSession == null) {
            try {
                String msg = createMessage("system", "服务未就绪，请稍后再试。");
                session.sendMessage(new TextMessage(msg));
            } catch (IOException e) {
                log.error("发送消息失败", e);
            }
            return;
        }

        String clientId = (String)session.getAttributes().get("wsClientId");
        if (clientId == null || clientId.isEmpty()) {
            clientId = session.getId();
        }

        // 封装对话消息，
        Map<String, String> reqData = new HashMap<>();
        reqData.put("clientId", clientId);
        reqData.put("action", "chat");
        reqData.put("content", message);

        try {
            String msg = createMessage("assistant", "正在思考中...");
            session.sendMessage(new TextMessage(msg));
            agentSession.sendMessage(new TextMessage(jsonMapper.writeValueAsString(reqData)));
        } catch (IOException e) {
            log.error("发送消息失败", e);
        }
    }

    // 广播消息给所有连接的客户端
    // public void broadcastMessage(String message) {
    //     userSessionMap.values().forEach(session -> {
    //         try {
    //             session.sendMessage(new TextMessage(message));
    //         } catch (IOException e) {
    //             log.error("广播消息失败", e);
    //         }
    //     });
    // }
}
