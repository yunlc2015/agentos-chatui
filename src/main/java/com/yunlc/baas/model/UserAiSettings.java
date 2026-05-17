package com.yunlc.baas.model;

import java.util.Date;

public class UserAiSettings {

    private int id;
    private int userId;
    private String provider;
    private String apiKey;

    // 用户设置, List<V1ServiceSettings> [{"service":"name1", "settings":{"name":"value"}},{...}]
    private String settings; 
    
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
    
    public String getProvider() {
        return provider;
    }
    public void setProvider(String provider) {
        this.provider = provider;
    }
    public String getSettings() {
        return settings;
    }
    public void setSettings(String settings) {
        this.settings = settings;
    }
   
    public Date getAddTime() {
        return addTime;
    }
    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }
    public String getApiKey() {
        return apiKey;
    }
    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    
}