package com.yunlc.agentos.chatui.config;

import java.text.SimpleDateFormat;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.*;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

@Configuration
public class ComponentConfig {
	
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

		// List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>(restTemplate.getInterceptors());

		// interceptors.add(new ClientHttpRequestInterceptor() {
		// 	@Override
		// 	public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution)
		// 			throws IOException {
		// 		return execution.execute(request, body);
		// 	}
		// });
		// restTemplate.setInterceptors(interceptors);

		return restTemplate;
	}
}
