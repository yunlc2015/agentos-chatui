package com.yunlc.baas.model;

import java.util.Date;

/***
 * 供应商
 */
public class LlmProvider {
    private int id;
    private String name;
    private String title;
    private String baseUrl;
    private String serviceClazz;
    private Date addTime;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getBaseUrl() {
        return baseUrl;
    }
    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }
    
    public Date getAddTime() {
        return addTime;
    }
    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }
    
    public String getServiceClazz() {
        return serviceClazz;
    }
    public void setServiceClazz(String serviceClazz) {
        this.serviceClazz = serviceClazz;
    }
    
}
