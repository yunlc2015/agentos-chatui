package com.yunlc.baas.service;

import java.util.List;

import com.yunlc.baas.model.AiAgent;
import com.yunlc.baas.model.LlmProvider;
import com.yunlc.baas.model.LlmProviderService;
import com.yunlc.baas.model.LlmTokenUsage;
import com.yunlc.baas.model.UserAiSettings;

public interface AiService {
    
// LlmProvider
    List<LlmProvider> selectLlmProviderList();

    List<LlmProvider> selectLlmProviderListByName(String name);

    // LlmProvider selectLlmProviderByNameAndKind(String name, String kind);

    LlmProviderService selectLlmProviderServiceByNameAndKind(String providerName, String string);

// UserAiSettings
    UserAiSettings selectUserAiSettingsByProvider(int userId, String provider);

// Other...
    void insertAiAgent(AiAgent agent);

    AiAgent selectAiAgentByUserIdAndAppId(int userId, int appId);

    void insertLlmTokenUsage(LlmTokenUsage tokenUsage);

    
}
