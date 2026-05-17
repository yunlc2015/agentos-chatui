package com.yunlc.baas.service;

import java.util.Map;

public class V1ServiceSettings {
    
    private String service;
    private Map<String, Object> settings;
    
    public String getService() {
        return service;
    }
    public void setService(String service) {
        this.service = service;
    }
    public Map<String, Object> getSettings() {
        return settings;
    }
    public void setSettings(Map<String, Object> settings) {
        this.settings = settings;
    }

}
