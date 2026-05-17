package com.yunlc.ai.impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore.PgDistanceType;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore.PgIndexType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Service;

import com.yunlc.ai.VectorService;
import com.yunlc.wss.config.AiConfig;
import com.yunlc.baas.model.Knowledge;

@Service
public class VectorServiceImpl implements VectorService{

    private Map<String, VectorStore> storeMap = new HashMap<>();

    @Autowired
    private AiConfig config;

    @Override
    public VectorStore getVectorStore(Knowledge knowledge, EmbeddingModel model, Map<String, Object> settingsMap) {
        String key = "store_" + knowledge.getId();
        if (storeMap.containsKey(key)) {
            return storeMap.get(key);
        }

        String vectorStore = (String)settingsMap.get("vectorStore");
        int dimensions = Integer.parseInt(settingsMap.get("dimensions").toString());

        if ("pgvector".equalsIgnoreCase(vectorStore)) {
            String userSchema = "schema_" + knowledge.getUserId();
            String appVector = "vector_" + knowledge.getId();

            DriverManagerDataSource dataSource = new DriverManagerDataSource();
            dataSource.setDriverClassName("org.postgresql.Driver");
            dataSource.setUrl(config.getPgVectorJdbcUrl() + "?search_path="+userSchema);
            dataSource.setUsername(config.getPgVectorUsername());
            dataSource.setPassword(config.getPgVectorPassword());

            JdbcTemplate template = new JdbcTemplate(dataSource);

            // knowledge.vectorStore
            PgVectorStore pgvs = PgVectorStore.builder(template, model)
                .dimensions(dimensions)
                .distanceType(PgDistanceType.COSINE_DISTANCE)
                .indexType(PgIndexType.HNSW)
                .initializeSchema(true)
                .schemaName(userSchema)
                .vectorTableName(appVector)
                .maxDocumentBatchSize(10000)
                .build();

            return pgvs;
        }

        return null;
    }
    
}
