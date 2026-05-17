package com.yunlc.baas.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.yunlc.baas.model.AppDownLog;
import com.yunlc.baas.model.IssueApplication;

import java.util.List;

@Repository
public interface ApplicationMapper {

    void insertAppDownLog(AppDownLog downLog);

    int countIssueApplicationList(
            @Param("scope") String scope,
            @Param("category") String cate,
            @Param("keyword") String keyword);

    List<IssueApplication> selectIssueApplicationList(
            @Param("scope") String scope,
            @Param("category") String cate,
            @Param("keyword") String keyword,
            @Param("offset") int offset,
            @Param("limit") int limit);
}
