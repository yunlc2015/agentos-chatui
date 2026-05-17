package com.yunlc.baas.model;

import java.util.Date;

public class LlmTokenUsage {

    private int id;
    private int userId;
    private int appId;  //应用Id
    private int projectId; //项目Id
    private String provider; //服务商
    private String kind;  //chat, embedding
    private int totalTokens;
    private int promptCacheHitTokens;
    private int promptTokens;
    private int completionsTokens;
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
    
    public int getAppId() {
        return appId;
    }
    public void setAppId(int appId) {
        this.appId = appId;
    }
    public int getProjectId() {
        return projectId;
    }
    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }
    public String getProvider() {
        return provider;
    }
    public void setProvider(String provider) {
        this.provider = provider;
    }
    public String getKind() {
        return kind;
    }
    public void setKind(String kind) {
        this.kind = kind;
    }
    public int getTotalTokens() {
        return totalTokens;
    }
    public void setTotalTokens(int totalTokens) {
        this.totalTokens = totalTokens;
    }
    public int getPromptCacheHitTokens() {
        return promptCacheHitTokens;
    }
    public void setPromptCacheHitTokens(int promptCacheHitTokens) {
        this.promptCacheHitTokens = promptCacheHitTokens;
    }
    public int getPromptTokens() {
        return promptTokens;
    }
    public void setPromptTokens(int promptTokens) {
        this.promptTokens = promptTokens;
    }
    public int getCompletionsTokens() {
        return completionsTokens;
    }
    public void setCompletionsTokens(int completionsTokens) {
        this.completionsTokens = completionsTokens;
    }
    public Date getAddTime() {
        return addTime;
    }
    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }

    
    
}
