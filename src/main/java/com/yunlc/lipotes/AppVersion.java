package com.yunlc.lipotes;

import java.util.Date;

public class AppVersion {

    private int id;
    private String appId;
    private String version;
    private String changelog;
    private String environments;
    private String variables;
    private String arguments;
    /**
     * 持久化文件夹, {"name1":"volumn1","name2:"volumn2"}
     */
    private String persistentFolders;
    private String entryPoints;
    private String deployerClazz;
    private String archiveFile;
    private int archiveFileLen;
    private String archiveFileHash;
    private String readinessPath;
    private Date addTime;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getChangelog() {
        return changelog;
    }

    public void setChangelog(String changelog) {
        this.changelog = changelog;
    }

    public String getDeployerClazz() {
        return deployerClazz;
    }

    public void setDeployerClazz(String deployerClazz) {
        this.deployerClazz = deployerClazz;
    }

    public String getEnvironments() {
        return environments;
    }

    public void setEnvironments(String environments) {
        this.environments = environments;
    }

    public String getVariables() {
        return variables;
    }

    public void setVariables(String variables) {
        this.variables = variables;
    }

    public String getArguments() {
        return arguments;
    }

    public void setArguments(String arguments) {
        this.arguments = arguments;
    }

    public String getEntryPoints() {
        return entryPoints;
    }

    public void setEntryPoints(String entryPoints) {
        this.entryPoints = entryPoints;
    }

    public String getArchiveFile() {
        return archiveFile;
    }

    public void setArchiveFile(String archiveFile) {
        this.archiveFile = archiveFile;
    }

    public int getArchiveFileLen() {
        return archiveFileLen;
    }

    public void setArchiveFileLen(int archiveFileLen) {
        this.archiveFileLen = archiveFileLen;
    }

    public String getArchiveFileHash() {
        return archiveFileHash;
    }

    public void setArchiveFileHash(String archiveFileHash) {
        this.archiveFileHash = archiveFileHash;
    }

    public String getReadinessPath() {
        return readinessPath;
    }

    public void setReadinessPath(String readinessPath) {
        this.readinessPath = readinessPath;
    }

    public String getPersistentFolders() {
        return persistentFolders;
    }

    public void setPersistentFolders(String persistentFolders) {
        this.persistentFolders = persistentFolders;
    }

    public Date getAddTime() {
        return addTime;
    }

    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }
}
