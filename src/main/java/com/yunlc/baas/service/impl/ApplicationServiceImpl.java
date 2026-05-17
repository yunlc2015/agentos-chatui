package com.yunlc.baas.service.impl;

import com.yunlc.PageList;
import com.yunlc.baas.dao.ApplicationMapper;
import com.yunlc.baas.model.AppDownLog;
import com.yunlc.baas.model.IssueApplication;
import com.yunlc.baas.service.ApplicationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationMapper mapper;

    @Override
    public PageList<IssueApplication> selectIssueApplicationList(String scope, String cate, String keyword, int state, int pageNo, int pageSize) {
        PageList<IssueApplication> pglist = new PageList<>(pageNo, pageSize);
        pglist.setTotal(mapper.countIssueApplicationList(scope, cate, keyword));
        if (pglist.getTotal() > 0) {
            pglist.setList(mapper.selectIssueApplicationList(scope, cate, keyword, pglist.getOffset(), pageSize));
        }
        return pglist;
    }

    @Override
    public void insertAppDownLog(AppDownLog downLog) {
        mapper.insertAppDownLog(downLog);
    }

}
