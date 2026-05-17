package com.yunlc.wss.server;

import io.netty.channel.Channel;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;

public abstract class WebSocketEndpointHandler {

    public abstract void onMessage(Channel channel, TextWebSocketFrame textFrame);

    public void onEvent(Channel channel, Object event) {

    }

    public void onBinary(Channel channel, BinaryWebSocketFrame binaryWebSocketFrame) {

    }

    public void onError(Channel channel, Throwable throwable) {

    }

    public void onClose(Channel channel) {

    }

    public void onOpen(Channel channel, FullHttpRequest req) {

    }

    public void beforeHandshake(String path, Channel channel) {

    }
    
}
