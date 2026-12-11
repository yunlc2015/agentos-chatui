package com.yunlc.agentos.chatui.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

import com.yunlc.agentos.chatui.impl.AgentWebSocketHandler;
import com.yunlc.agentos.chatui.impl.AgentHandshakeInterceptor;
import com.yunlc.agentos.chatui.impl.UserHandshakeInterceptor;
import com.yunlc.agentos.chatui.impl.MessageHandler;
import com.yunlc.agentos.chatui.impl.UserWebSocketHandler;

/**
 * 
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    @Autowired
    private MessageHandler messageHandler;
    @Autowired
    private UserHandshakeInterceptor userHandshakeInterceptor;
    @Autowired
    private AgentHandshakeInterceptor agentHandshakeInterceptor;

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(userWebSocketHandler(), "/ws")
                .addInterceptors(userHandshakeInterceptor)
                .setAllowedOrigins("*"); // 允许跨域访问

        registry.addHandler(agentWebSocketHandler(), "/agent")
                .addInterceptors(agentHandshakeInterceptor)
                .setAllowedOrigins("*"); // 允许跨域访问
    }

    @Bean
    public WebSocketHandler userWebSocketHandler() {
        return new UserWebSocketHandler(messageHandler);
    }
    
    @Bean
    public WebSocketHandler agentWebSocketHandler() {
        return new AgentWebSocketHandler(messageHandler);
    }
}