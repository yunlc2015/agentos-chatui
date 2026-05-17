package com.yunlc.lipotes;

import java.util.Date;
import java.util.List;

/**
 * 应用
 */
public class Application {

    private int id;
    private String appId;
    private String appNo;
    private String name;
    private String category;
    private String coverPath;
    private String summary;
    private String intro;
    private String guide;
    private int multiInstance;
    private int stateful;
    private String remark;
    private String indexUrl;
    private String manageUrl;
    private int openSource; // 开源软件
    private String license; // 开源协议
    private String officialUrl; // 官方主页
    private int state;
    private String platforms;
    private Date addTime;
    private List<AppVersion> versionList;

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

    public String getCoverPath() {
        return coverPath;
    }

    public void setCoverPath(String coverPath) {
        this.coverPath = coverPath;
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

    public String getGuide() {
        return guide;
    }

    public void setGuide(String guide) {
        this.guide = guide;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getIndexUrl() {
        return indexUrl;
    }

    public void setIndexUrl(String indexUrl) {
        this.indexUrl = indexUrl;
    }

    public String getManageUrl() {
        return manageUrl;
    }

    public void setManageUrl(String manageUrl) {
        this.manageUrl = manageUrl;
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public String getPlatforms() {
        return platforms;
    }
    public void setPlatforms(String platforms) {
        this.platforms = platforms;
    }

    public Date getAddTime() {
        return addTime;
    }

    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }

    public int getOpenSource() {
        return openSource;
    }

    public void setOpenSource(int openSource) {
        this.openSource = openSource;
    }

    public String getLicense() {
        return license;
    }

    public void setLicense(String license) {
        this.license = license;
    }

    public String getOfficialUrl() {
        return officialUrl;
    }

    public void setOfficialUrl(String officialUrl) {
        this.officialUrl = officialUrl;
    }

    public String getAppNo() {
        return appNo;
    }

    public void setAppNo(String appNo) {
        this.appNo = appNo;
    }

    public int getMultiInstance() {
        return multiInstance;
    }

    public void setMultiInstance(int multiInstance) {
        this.multiInstance = multiInstance;
    }

    public int getStateful() {
        return stateful;
    }

    public void setStateful(int stateful) {
        this.stateful = stateful;
    }

    public List<AppVersion> getVersionList() {
        return versionList;
    }

    public void setVersionList(List<AppVersion> versionList) {
        this.versionList = versionList;
    }
}
