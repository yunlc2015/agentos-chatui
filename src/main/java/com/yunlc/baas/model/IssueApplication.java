package com.yunlc.baas.model;

import java.util.Date;

/**
 * 应用
 */
public class IssueApplication {

    private int id;
    private String appId;
    private String name;
    private String category;
    private String summary;
    private String coverPath;
    private int servicerId;
    private String scope;
    private int state;
    /**
     * 开放第三方服务商
     */
    private int thirdServicer;
    private Date addTime;

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getCoverPath() {
        return coverPath;
    }

    public void setCoverPath(String coverPath) {
        this.coverPath = coverPath;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public Date getAddTime() {
        return addTime;
    }

    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }

    public int getServicerId() {
        return servicerId;
    }

    public void setServicerId(int servicerId) {
        this.servicerId = servicerId;
    }

    public int getThirdServicer() {
        return thirdServicer;
    }

    public void setThirdServicer(int thirdServicer) {
        this.thirdServicer = thirdServicer;
    }
}
