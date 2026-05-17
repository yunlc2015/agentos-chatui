package com.yunlc.baas.service;

import com.yunlc.PageList;
import com.yunlc.baas.model.AppDownLog;
import com.yunlc.baas.model.IssueApplication;

public interface ApplicationService {

    PageList<IssueApplication> selectIssueApplicationList(
            String scope, String cate, String keyword, int state, int pageNo, int pageSize);

    void insertAppDownLog(AppDownLog downLog);
}
