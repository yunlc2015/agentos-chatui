package com.yunlc.agentos.chatui.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 
 */
public class UserWebSocketHandler extends TextWebSocketHandler {

    private static Logger log = LoggerFactory.getLogger(UserWebSocketHandler.class);
    
    private MessageHandler msgHandler;

    public UserWebSocketHandler(MessageHandler msgHandler) {
        this.msgHandler = msgHandler;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        msgHandler.addUserSession(session);
        log.info("用户连接建立成功：{}", session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        log.info("收到消息：{}", payload);

        msgHandler.handleUserMessage(session, payload);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        msgHandler.closeUserSession(session, status);
        log.info("用户连接关闭：{}", session.getId());
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        log.error("用户传输错误", exception);
    }

}