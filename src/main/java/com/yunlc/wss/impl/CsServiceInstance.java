package com.yunlc.wss.impl;

import org.springframework.beans.factory.annotation.Autowired;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yunlc.baas.model.AppProject;
import com.yunlc.baas.service.AiService;

public class CsServiceInstance {
    
    @Autowired
    private ObjectMapper jsonMapper;

    @Autowired
    private AiService aiService;

    private AppProject project;
    private String custId;

    public CsServiceInstance(AppProject project, String custId) {
        this.project = project;
        this.custId = custId;
    }

    public void init() {

        // 初始化Ai服务

        // 获取提示词

        // 获取用户历史提问
    }

    public String completions(String prompt) {

        // 调用AI
        
        // 查询记录入库

        // 用量记录

        // 更新历史

        return "";
    }

}
