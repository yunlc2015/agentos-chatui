package com.yunlc.baas.service;

import java.util.List;

import com.yunlc.baas.model.Knowledge;

public interface KnowledgeService {

    Knowledge selectKnowledgeByProjectIdAndUserId(int projectId, int userId);

    List<Knowledge> selectKnowledgeListByUserId(int id);

    Knowledge selectKnowledgeByIdAndUserId(int id, int id2);
    
}
