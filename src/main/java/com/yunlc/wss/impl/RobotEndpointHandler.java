package com.yunlc.wss.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yunlc.wss.server.WebSocketEndpointHandler;

import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;

/**
 * 机器人应用
 */
@Component
public class RobotEndpointHandler extends WebSocketEndpointHandler {

    @Autowired
    private ObjectMapper jsonMapper;

    @Override
    public void onMessage(Channel channel, TextWebSocketFrame textFrame) {
        String msg = textFrame.text();
        channel.writeAndFlush(new TextWebSocketFrame("收到消息："+msg));
    }
    
}
