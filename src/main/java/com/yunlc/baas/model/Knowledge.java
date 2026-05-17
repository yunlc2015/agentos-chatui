package com.yunlc.baas.model;

import java.util.Date;

public class Knowledge {
    private int id;
    private int userId;
    private String summary;
    private String serviceSettings;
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
    public String getSummary() {
        return summary;
    }
    public void setSummary(String summary) {
        this.summary = summary;
    }
    public Date getAddTime() {
        return addTime;
    }
    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }
    public String getServiceSettings() {
        return serviceSettings;
    }
    public void setServiceSettings(String serviceSettings) {
        this.serviceSettings = serviceSettings;
    }

}
