package com.yunlc.wss.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Value("${ai.pgvector.jdbc-url}")
    private String pgVectorJdbcUrl;

    @Value("${ai.pgvector.username}")
    private String pgVectorUsername;

    @Value("${ai.pgvector.password}")
    private String pgVectorPassword;

    public String getPgVectorJdbcUrl() { return pgVectorJdbcUrl; }

    public String getPgVectorUsername() { return pgVectorUsername; }

    public String getPgVectorPassword() { return pgVectorPassword; }
}
