package com.yunlc.baas.model;

import java.util.Date;

public class AppProject {
    
    private int id;
    private int appId;
    private String name;
    private int productId;
    private int userId;
    private String kind;  //iot, cs
    private String token;
    private String serialno;
    private String clientId;
    private String thirdProjectId;

    //用户设置 Map<String, Object> {"name1":"value1","name2":"value2"}
    private String userSettings;  

    //服务设置 List<V1ServiceSettings> [{"service":"name1","settings":{"name":"value"}},{...}]
    private String serviceSettings;  

    private Date addTime;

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
    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }
    public String getSerialno() {
        return serialno;
    }
    public void setSerialno(String serialno) {
        this.serialno = serialno;
    }
    public String getClientId() {
        return clientId;
    }
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }
    public Date getAddTime() {
        return addTime;
    }
    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getThirdProjectId() {
        return thirdProjectId;
    }
    public void setThirdProjectId(String thirdProjectId) {
        this.thirdProjectId = thirdProjectId;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getKind() {
        return kind;
    }
    public void setKind(String kind) {
        this.kind = kind;
    }
    public String getUserSettings() {
        return userSettings;
    }
    public void setUserSettings(String userSettings) {
        this.userSettings = userSettings;
    }
    public String getServiceSettings() {
        return serviceSettings;
    }
    public void setServiceSettings(String serviceSettings) {
        this.serviceSettings = serviceSettings;
    }
    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }

}
