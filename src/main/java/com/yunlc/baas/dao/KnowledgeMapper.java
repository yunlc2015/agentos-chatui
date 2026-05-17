package com.yunlc.baas.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.yunlc.baas.model.Knowledge;

@Repository
public interface KnowledgeMapper {

    Knowledge selectKnowledgeByProjectIdAndUserId(
        @Param("projectId")int projectId,
        @Param("userId")int userId);

    List<Knowledge> selectKnowledgeListByUserId(
        @Param("userId")int userId);

    Knowledge selectKnowledgeByIdAndUserId(
        @Param("id")int id, 
        @Param("userId")int userId);
    
}
