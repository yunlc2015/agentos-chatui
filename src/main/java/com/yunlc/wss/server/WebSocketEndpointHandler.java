package com.yunlc.wss.server;

import java.util.List;
import java.util.Map;

import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;

public abstract class WebSocketEndpointHandler {

    public abstract void onMessage(Channel channel, TextWebSocketFrame frame);

    public void onEvent(Channel channel, Object event) {

    }

    public void onBinary(Channel channel, BinaryWebSocketFrame frame) {

    }

    public void onError(Channel channel, Throwable throwable) {

    }

    public void onClose(Channel channel) {

    }

    public void onOpen(Channel channel, String path, Map<String, List<String>> parameters) {

    }

    public boolean beforeHandshake(Channel channel, String path, Map<String, List<String>> parameters) {

        return true;
    }
    
}
