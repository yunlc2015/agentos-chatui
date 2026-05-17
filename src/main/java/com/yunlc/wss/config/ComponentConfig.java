package com.yunlc.wss.config;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.yunlc.lipotes.BaseService;
import com.yunlc.lipotes.jwt.JwtConstant;
import com.yunlc.lipotes.jwt.JwtGenerator;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.*;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

@Configuration
@ComponentScan({
        "com.yunlc.ai",
        "com.yunlc.baas",
		"com.yunlc.wss"
})
public class ComponentConfig {
	
	@Bean("logTaskExecutor")
    public TaskExecutor logTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(10); // 设置核心线程数
        executor.setMaxPoolSize(20); // 设置最大线程数
        executor.setQueueCapacity(100); // 设置队列容量
        executor.setThreadNamePrefix("log-async-"); // 设置线程名称前缀
        executor.initialize();
        return executor;
    }
	
	@Bean
	public BaseService baseService() {
		return new BaseService();
	}

	@Bean
	public ObjectMapper objectMapper() {
		ObjectMapper om = new ObjectMapper();
		om.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		
		SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		om.setDateFormat(fmt);

		return om;
	}

	@Bean
	public RestTemplate restTemplate() {
		
		SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(3000);
        requestFactory.setReadTimeout(3000);
        RestTemplate restTemplate = createRestTemplate(requestFactory);
        
		return restTemplate;
	}

	private RestTemplate createRestTemplate(ClientHttpRequestFactory requestFactory) {

		RestTemplate restTemplate = new RestTemplate();
		if (requestFactory != null) {
			restTemplate.setRequestFactory(requestFactory);
		}

		List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>(restTemplate.getInterceptors());

		interceptors.add(new ClientHttpRequestInterceptor() {
			@Override
			public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution)
					throws IOException {
				String jwtHeader = JwtGenerator.createJWT("api", "yunlc-api", JwtConstant.SERVICE_SECRET);
				request.getHeaders().add(JwtConstant.AUTH_HEADER_KEY, JwtConstant.TOKEN_PREFIX + jwtHeader);
				return execution.execute(request, body);
			}
		});
		restTemplate.setInterceptors(interceptors);

		return restTemplate;
	}
}
