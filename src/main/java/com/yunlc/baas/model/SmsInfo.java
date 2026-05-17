package com.yunlc.baas.model;

import java.util.Date;

public class SmsInfo {
    private int id;
    private int licenseId;
    private String mobile;
    private String category;
    private String data;
    private String clientIp;
    private Date addTime;
    private String thirdCode;
    private String thirdMsg;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getLicenseId() {
        return licenseId;
    }
    public void setLicenseId(int licenseId) {
        this.licenseId = licenseId;
    }
    public String getMobile() {
        return mobile;
    }
    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public String getData() {
        return data;
    }
    public void setData(String data) {
        this.data = data;
    }
    public String getThirdCode() {
        return thirdCode;
    }
    public void setThirdCode(String thirdCode) {
        this.thirdCode = thirdCode;
    }
    public String getThirdMsg() {
        return thirdMsg;
    }
    public void setThirdMsg(String thirdMsg) {
        this.thirdMsg = thirdMsg;
    }
    public Date getAddTime() {
        return addTime;
    }
    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }
    public String getClientIp() {
        return clientIp;
    }
    public void setClientIp(String clientIp) {
        this.clientIp = clientIp;
    }

    
}
