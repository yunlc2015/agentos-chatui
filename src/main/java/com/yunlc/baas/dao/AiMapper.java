package com.yunlc.baas.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.yunlc.baas.model.LlmProvider;
import com.yunlc.baas.model.LlmProviderService;
import com.yunlc.baas.model.LlmTokenUsage;
import com.yunlc.baas.model.AiAgent;
import com.yunlc.baas.model.UserAiSettings;

@Repository
public interface AiMapper {

    LlmProviderService selectLlmProviderServiceByNameAndKind(
        @Param("name")String name,
        @Param("kind")String kind);

    UserAiSettings selectUserAiSettingsByProvider(
        @Param("userId")int userId, 
        @Param("provider")String provider);

    void insertAiAgent(AiAgent agent);

    AiAgent selectAiAgentByUserIdAndAppId(
        @Param("userId")int userId, 
        @Param("appId")int appId);

    void insertLlmTokenUsage(LlmTokenUsage tokenUsage);

    List<LlmProvider> selectLlmProviderList();

    List<LlmProvider> selectLlmProviderListByName(
        @Param("name")String name);

}
