package com.yunlc.baas.model;

/**
 * LLM供应商服务
 */
public class LlmProviderService {
    
    private int id;
    private int providernName;

    //chat(对话),embedding(文本嵌入),asr(声音识别),tts(文本转声音),text-image(图片生成),text-video(视频生成),image-explain(图片理解)
    private String serviceKind;  

    private String servicePath;

    //配置 List<V1SettingsItem> [{"name":"name1","title":"","inputMode":""},{...}]
    private String serviceConfig; 

    //Join
    private String baseUrl;
    //Join
    private String serviceClazz;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getProvidernName() {
        return providernName;
    }
    public void setProvidernName(int providernName) {
        this.providernName = providernName;
    }
    public String getServicePath() {
        return servicePath;
    }
    public void setServicePath(String servicePath) {
        this.servicePath = servicePath;
    }
    public String getServiceKind() {
        return serviceKind;
    }
    public void setServiceKind(String serviceKind) {
        this.serviceKind = serviceKind;
    }

    public String getServiceConfig() {
        return serviceConfig;
    }
    public void setServiceConfig(String serviceConfig) {
        this.serviceConfig = serviceConfig;
    }
    
    public String getBaseUrl() {
        return baseUrl;
    }
    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }
    public String getServiceClazz() {
        return serviceClazz;
    }
    public void setServiceClazz(String serviceClazz) {
        this.serviceClazz = serviceClazz;
    }

    
}
