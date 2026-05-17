package com.yunlc.baas.model;

import java.util.Date;

/**
 * 产品
 */
public class Product {
    
    private int id;
    private String model; // 型号
    private int vendorId;
    private String name;
    private String coverPath;
    private int useSerialno;  // 使用序列号
    private String intro;
    private Date addTime;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public int getVendorId() {
        return vendorId;
    }
    public void setVendorId(int vendorId) {
        this.vendorId = vendorId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Date getAddTime() {
        return addTime;
    }
    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }
    public String getCoverPath() {
        return coverPath;
    }
    public void setCoverPath(String coverPath) {
        this.coverPath = coverPath;
    }
    public String getIntro() {
        return intro;
    }
    public void setIntro(String intro) {
        this.intro = intro;
    }
    public int getUseSerialno() {
        return useSerialno;
    }
    public void setUseSerialno(int useSerialno) {
        this.useSerialno = useSerialno;
    }

    
    
}
