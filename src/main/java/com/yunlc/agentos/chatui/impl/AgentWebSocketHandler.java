package com.yunlc.agentos.chatui.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

public class AgentWebSocketHandler extends TextWebSocketHandler {
    
    private static Logger log = LoggerFactory.getLogger(AgentWebSocketHandler.class);
    
    private MessageHandler msgHandler;

    public AgentWebSocketHandler(MessageHandler msgHandler) {
        this.msgHandler = msgHandler;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        msgHandler.setAgentSession(session);
        log.info("智能体连接建立成功：{}", session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        log.info("智能体收到消息：{}", payload);

        msgHandler.handleAgentMessage(session, payload);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        msgHandler.closeAgentSession(session, status);
        log.info("智能体连接关闭：{}", session.getId());
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("智能体传输错误", exception);
    }


}
