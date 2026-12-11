package com.yunlc.agentos.chatui.impl;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import com.yunlc.agentos.chatui.util.CryptoUtil;
import com.yunlc.agentos.chatui.Constants;

/**
 * 智能体WebSocket通道连接时的握手校验，防止非法连接
 * AgentHandshakeInterceptor
 */
@Component
public class AgentHandshakeInterceptor  implements HandshakeInterceptor {

    private static Logger log = LoggerFactory.getLogger(UserHandshakeInterceptor.class);
    
    @Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response,
                                   WebSocketHandler wsHandler, Map<String, Object> attributes) {
       
        // 从Url Query中找 appid, ts, sign
        String appId = "";
        String sign = "";
        String query = request.getURI().getQuery();
        if (query != null) {
            for (String pair : query.split("&")) {
                String[] kv = pair.split("=", 2);
                if (kv.length == 2) {
                    if (kv[0].equalsIgnoreCase("appid")) {
                        appId = kv[1];
                    } else if (kv[0].equalsIgnoreCase("sign")) {
                        sign = kv[1];
                    }
                }
            }
        }

        if (appId.isEmpty() || sign.isEmpty() || !appId.equalsIgnoreCase(Constants.APP_ID)) {
            log.error("无效的URL");
            return false;
        }

        String nonceStr = "abcdefg";
        // 验签
        String signText = String.format("%s-%s-%s", appId, nonceStr, Constants.ENCRYPT_KEY);
        String signed = CryptoUtil.MD5(signText);
        if (!sign.equalsIgnoreCase(signed)) {
            log.error("无效的签名");
            return false;
        }
        
        return true;
    }

    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response, 
                                WebSocketHandler wsHandler, Exception ex) {
        
    }
    
}
