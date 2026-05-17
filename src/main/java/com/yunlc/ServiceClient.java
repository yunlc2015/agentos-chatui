package com.yunlc;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yunlc.wss.config.AppConfig;
import com.yunlc.lipotes.jwt.JwtConstant;
import com.yunlc.lipotes.jwt.JwtGenerator;

public class ServiceClient {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    
    @Autowired
    protected ObjectMapper jsonMapper;
    @Autowired
    protected AppConfig config;

    private RestTemplate template;

    private static LRUCache<String, CacheItem> cacheMap = new LRUCache<>(1000);
    
    protected class CacheItem {
        
        private Object result;
        private long timestamp;

        private CacheItem(Object result) {
            this.result = result;
            this.timestamp = System.currentTimeMillis() / 1000;
        }

        public Object getResult() {
            return result;
        }

        public boolean isValid() {
            return System.currentTimeMillis() / 1000 - timestamp < 300; // 5min
        }
    }

    protected Object getCache(String url) {
        CacheItem item = cacheMap.get(url);
        if (item==null || !item.isValid()) {
            return null;
        }
        return item.getResult();
    }

    protected void putCache(String url, Object data) {
        cacheMap.put(url, new CacheItem(data));
    }

    protected RestTemplate getRestTemplate() {
        if (template == null) {
            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
            // requestFactory.setReadTimeout(config.getHttpClientReadTimeout());
            // requestFactory.setConnectTimeout(config.getHttpClientConnectTimeout());
            
            template = new RestTemplate();
            template.setRequestFactory(requestFactory);

            template.getInterceptors().add(new LogRequestInterceptor());
        }

        return template;
    }

    private class LogRequestInterceptor implements ClientHttpRequestInterceptor {

        @Override
        public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution)
                throws IOException {
            log.debug("请求URL：{}", request.getURI());
            return execution.execute(request, body);
        }
    }

    protected HttpHeaders getHttpHeaders(String callerId) {

        HttpHeaders headers = new HttpHeaders();
        String jwtHeader = JwtGenerator.createJWT( callerId, "yunlc-api", JwtConstant.SERVICE_SECRET);
        headers.add(JwtConstant.AUTH_HEADER_KEY, JwtConstant.TOKEN_PREFIX + jwtHeader);
        return headers;
    }
    
    protected <T> JsonResult<T> getResult(String response, JavaType javaType) {
        try {
            JsonResult<T> result = jsonMapper.readValue(response, javaType);
            return result;
        } catch (IOException ex) {
            ex.printStackTrace();
            return JsonResult.fail(-1, ex.getLocalizedMessage());
        }
    }
    
    protected String _s(String str) {
        return str != null ? str : "";
    }

    protected void logIfError(JsonResult<?> jsonRet) {
        if (jsonRet.getErrCode() != 0) {
            log.error(jsonRet.getErrMsg());
        }
    }
}
