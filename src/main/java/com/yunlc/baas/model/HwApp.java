package com.yunlc.baas.model;

import java.util.Date;

/**
 * 硬件应用
 */
public class HwApp {
    
    private int id;
    private int userId;
    private String appId;
    private String name;
    private String summary;
    private String intro;
    private String kind;

    // 应用配置， List<V1SettingsGroup>  [{"name":"name1","title":"...","settings":[{"name":"...","name2":"..."},{}]},{...}]
    private String appConfig;

    // 服务配置，List<Map<String, Object>> [{"service":"chat","settings":{...}},{...}] 
    private String serviceConfig;
    private Date addTime;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getAppId() {
        return appId;
    }
    public void setAppId(String appId) {
        this.appId = appId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSummary() {
        return summary;
    }
    public void setSummary(String summary) {
        this.summary = summary;
    }
    public String getIntro() {
        return intro;
    }
    public void setIntro(String intro) {
        this.intro = intro;
    }
    public Date getAddTime() {
        return addTime;
    }
    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }
    public String getKind() {
        return kind;
    }
    public void setKind(String kind) {
        this.kind = kind;
    }
    public String getAppConfig() {
        return appConfig;
    }
    public void setAppConfig(String appConfig) {
        this.appConfig = appConfig;
    }
    public String getServiceConfig() {
        return serviceConfig;
    }
    public void setServiceConfig(String serviceConfig) {
        this.serviceConfig = serviceConfig;
    }
    
    
}
