package com.yunlc.baas.model;

import java.util.Date;

public class ServiceLog {
    
    private int id;
    private int appId;
    private String clientId;
    private int userId;
    private String category;
    private String actionName;
    private String actionDescr;
    private String actionDescr2;
    private String result;
    private int duration;
    private Date logTime;
    private String logIp;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getAppId() {
        return appId;
    }
    public void setAppId(int appId) {
        this.appId = appId;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public String getActionName() {
        return actionName;
    }
    public void setActionName(String actionName) {
        this.actionName = actionName;
    }
    public String getActionDescr() {
        return actionDescr;
    }
    public void setActionDescr(String actionDescr) {
        this.actionDescr = actionDescr;
    }
    public String getActionDescr2() {
        return actionDescr2;
    }
    public void setActionDescr2(String actionDescr2) {
        this.actionDescr2 = actionDescr2;
    }
    public String getResult() {
        return result;
    }
    public void setResult(String result) {
        this.result = result;
    }
    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public Date getLogTime() {
        return logTime;
    }
    public void setLogTime(Date logTime) {
        this.logTime = logTime;
    }
    public String getLogIp() {
        return logIp;
    }
    public void setLogIp(String logIp) {
        this.logIp = logIp;
    }
    public String getClientId() {
        return clientId;
    }
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }


}
