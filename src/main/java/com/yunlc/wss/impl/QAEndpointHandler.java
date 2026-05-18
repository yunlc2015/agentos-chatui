package com.yunlc.wss.impl;

import java.util.Map;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yunlc.JsonResult;

import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.util.AttributeKey;

/**
 * 问答应用WebSocket端点处理
 */
@Component
public class QAEndpointHandler extends AppEndpointHandler {

    private static final AttributeKey<QAServiceInstance> INSTANCE_KEY = AttributeKey.newInstance("INSTANCE_KEY");

    @Autowired
    private ApplicationContext appContext;
    @Autowired
    private ObjectMapper jsonMapper;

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
        QAServiceInstance instance = new QAServiceInstance(channel.attr(PROJECT_KEY).get(), custId);
        appContext.getAutowireCapableBeanFactory().autowireBean(instance);
        
        channel.attr(INSTANCE_KEY).set(instance);

        return true;
    }

    @Override
    public void onOpen(Channel channel, String path, Map<String, List<String>> parameters) {
        super.onOpen(channel, path, parameters);

        QAServiceInstance context = channel.attr(INSTANCE_KEY).get();
        context.init();
    }

    @Override
    public void onMessage(Channel channel, TextWebSocketFrame textFrame) {
        super.onMessage(channel, textFrame);
        
        String msg = textFrame.text();
        QAServiceInstance context = channel.attr(INSTANCE_KEY).get();
        
        JsonResult<Map<String, Object>> response = context.completions(msg);

        String message = "";
        try {
            message = jsonMapper.writeValueAsString(response);
            channel.writeAndFlush(new TextWebSocketFrame(message));
        } catch (IOException ex) {
            log.error(ex.getMessage(), ex);
        }

    }
    
}
