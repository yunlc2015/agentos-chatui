package com.yunlc.wss.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${spring.profiles.active}")
    private String activeProfile;

    @Value("${app.archive-path}")
    private String archivePath;

    @Value("${app.upload-path}")
    private String uploadPath;

    @Value("${app.base-service}")
    private String baseService;

    @Value("${app.wss.port}")
    private int wssPort;

    public String getArchivePath() { return archivePath; }

    public String getUploadPath() { return uploadPath; }

    public String getBaseService() { return baseService; }

    public String getActiveProfile() { return activeProfile; }

    public int getWssPort() { return wssPort; }
}
