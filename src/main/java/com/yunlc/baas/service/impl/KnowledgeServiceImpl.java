package com.yunlc.baas.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yunlc.baas.dao.KnowledgeMapper;
import com.yunlc.baas.model.Knowledge;
import com.yunlc.baas.service.KnowledgeService;

@Service
public class KnowledgeServiceImpl implements KnowledgeService {

    @Autowired
    private KnowledgeMapper mapper;
    
    @Override
    public Knowledge selectKnowledgeByProjectIdAndUserId(int projectId, int userId) {
        return mapper.selectKnowledgeByProjectIdAndUserId( projectId, userId);
    }

    @Override
    public List<Knowledge> selectKnowledgeListByUserId(int userId) {
        return mapper.selectKnowledgeListByUserId(userId);
    }

    @Override
    public Knowledge selectKnowledgeByIdAndUserId(int id, int userId) {
        return mapper.selectKnowledgeByIdAndUserId(id, userId);
    }
    
}
