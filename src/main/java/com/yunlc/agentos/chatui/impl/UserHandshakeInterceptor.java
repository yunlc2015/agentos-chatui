package com.yunlc.agentos.chatui.impl;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import com.yunlc.agentos.chatui.Constants;
import com.yunlc.agentos.chatui.util.CryptoUtil;

@Component
public class UserHandshakeInterceptor  implements HandshakeInterceptor {

    private static Logger log = LoggerFactory.getLogger(UserHandshakeInterceptor.class);
    
    @Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response,
                                   WebSocketHandler wsHandler, Map<String, Object> attributes) {
        // 从 Cookie 头中解析ClientId
        String clientId = resolveClientId(request);
        // 放入 attributes，后续在 WebSocketSession 中可获取
        attributes.put("wsClientId", clientId);

        // 从Url Query中找 sign 和 ts
        String sign = "";
        String ts = "";  
        String query = request.getURI().getQuery();
        if (query != null) {
            for (String pair : query.split("&")) {
                String[] kv = pair.split("=", 2);
                if (kv.length == 2) {
                    if (kv[0].equalsIgnoreCase("sign")) {
                        sign = kv[1];
                    } else if (kv[0].equalsIgnoreCase("ts")) {
                        ts = kv[1];
                    }
                }
            }
        }

        if (sign.isEmpty()) {
            log.error("无效的URL");
            return false;
        }

        // 验签
        String signText = String.format("%s-%s-%s", clientId, ts, Constants.ENCRYPT_KEY);
        if (!sign.equalsIgnoreCase(CryptoUtil.MD5(signText))) {
            log.error("无效的签名");
            return false;
        }
        
        return true;
    }

    private String resolveClientId(ServerHttpRequest request) {
        List<String> cookies = request.getHeaders().get(HttpHeaders.COOKIE);
        if (cookies != null) {
            for (String cookieStr : cookies) {
                String[] cookieArr = cookieStr.split(";");
                for (String cookie : cookieArr) {
                    String[] strs = cookie.split("=");
                    if (strs[0].trim().equalsIgnoreCase("wsClientId")) {
                        return strs[1].trim();
                    }
                }
            }
        }
        return null;
    }

    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response, 
                                WebSocketHandler wsHandler, Exception ex) {
        
    }
}

