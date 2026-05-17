package com.yunlc.baas.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yunlc.baas.dao.AiMapper;
import com.yunlc.baas.model.AiAgent;
import com.yunlc.baas.model.LlmProvider;
import com.yunlc.baas.model.LlmProviderService;
import com.yunlc.baas.model.LlmTokenUsage;
import com.yunlc.baas.model.UserAiSettings;
import com.yunlc.baas.service.AiService;

@Service
public class AiServiceImpl implements AiService {
    
    @Autowired
    private AiMapper mapper;
    
    @Override
    public List<LlmProvider> selectLlmProviderList() {
        return mapper.selectLlmProviderList();
    }

    @Override
    public LlmProviderService selectLlmProviderServiceByNameAndKind(String name, String kind) {
        return mapper.selectLlmProviderServiceByNameAndKind(name, kind);
    }

    @Override
    public List<LlmProvider> selectLlmProviderListByName(String name) {
        return mapper.selectLlmProviderListByName(name);
    }

    @Override
    public UserAiSettings selectUserAiSettingsByProvider(int userId, String provider) {
        return mapper.selectUserAiSettingsByProvider(userId, provider);
    }

    @Override
    public void insertAiAgent(AiAgent agent) {
        mapper.insertAiAgent(agent);
    }

    @Override
    public AiAgent selectAiAgentByUserIdAndAppId(int userId, int appId) {
        return mapper.selectAiAgentByUserIdAndAppId(userId, appId);
    }

    @Override
    public void insertLlmTokenUsage(LlmTokenUsage tokenUsage) {
        mapper.insertLlmTokenUsage(tokenUsage);
    }

}
