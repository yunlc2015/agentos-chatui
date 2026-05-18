package com.yunlc.wss.impl;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import com.yunlc.baas.model.AppProject;
import com.yunlc.baas.service.AppService;
import com.yunlc.wss.server.WebSocketEndpointHandler;

import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.util.AttributeKey;

public class AppEndpointHandler extends WebSocketEndpointHandler {

    protected final Logger log = LoggerFactory.getLogger(this.getClass());
    
    protected static final AttributeKey<AppProject> PROJECT_KEY = AttributeKey.newInstance("project");

    @Autowired
    protected AppService appService;

    @Override
    public boolean beforeHandshake(Channel channel, String path, Map<String, List<String>> parameters) {

        if (!parameters.containsKey("token")) {
            log.error("token未设置");
            return false;
        }

        String token = parameters.get("token").get(0);
        AppProject project = appService.selectAppProjectBySerialno2(token);
        if (project == null) {
            log.error("无效的Token: {}", token);
            return false;
        }
        
        channel.attr(PROJECT_KEY).set(project);
        return true;
    }

    @Override
    public void onMessage(Channel channel, TextWebSocketFrame textFrame) {
    
    }
    
}
