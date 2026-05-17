package com.yunlc.ai;

import java.util.Map;

import org.springframework.ai.embedding.EmbeddingModel;

import com.yunlc.baas.model.LlmProviderService;

public interface EmbeddingService {
    
    EmbeddingModel getEmbeddingModel(LlmProviderService service, Map<String, Object> settingsMap);

}
