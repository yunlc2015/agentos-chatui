package com.yunlc.wss.impl;

import java.util.Map;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;


import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.util.AttributeKey;

/**
 * 客服应用
 */
@Component
public class CsEndpointHandler extends AppEndpointHandler {

    private static final AttributeKey<CsServiceInstance> INSTANCE_KEY = AttributeKey.newInstance("INSTANCE_KEY");

    @Autowired
    private ApplicationContext appContext;

    @Override
    public boolean beforeHandshake(Channel channel, String path, Map<String, List<String>> parameters) {

        boolean allow = super.beforeHandshake(channel, path, parameters);
        if (!allow) {
            return allow;
        }

        if (!parameters.containsKey("custid")) {
            log.error("custid未设置");
            return false;
        }

        String custId = parameters.get("custid").get(0);
        // 不同的custId对应不同的CsServiceInstance
        CsServiceInstance instance = new CsServiceInstance(channel.attr(PROJECT_KEY).get(), custId);
        appContext.getAutowireCapableBeanFactory().autowireBean(instance);
        
        channel.attr(INSTANCE_KEY).set(instance);

        return true;
    }

    @Override
    public void onOpen(Channel channel, String path, Map<String, List<String>> parameters) {
        super.onOpen(channel, path, parameters);

        CsServiceInstance context = channel.attr(INSTANCE_KEY).get();
        context.init();
    }

    @Override
    public void onMessage(Channel channel, TextWebSocketFrame textFrame) {
        super.onMessage(channel, textFrame);
        
        String msg = textFrame.text();
        CsServiceInstance context = channel.attr(INSTANCE_KEY).get();
        String response = context.completions(msg);

        channel.writeAndFlush(new TextWebSocketFrame(response));
    }
    
}
