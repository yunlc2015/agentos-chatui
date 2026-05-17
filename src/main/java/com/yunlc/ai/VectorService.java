package com.yunlc.ai;

import java.util.Map;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;

import com.yunlc.baas.model.Knowledge;

public interface VectorService {
    
    VectorStore getVectorStore(Knowledge knowledge, EmbeddingModel model, Map<String, Object> settingsMap);
    
}
