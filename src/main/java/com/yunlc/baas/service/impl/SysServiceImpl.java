package com.yunlc.baas.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yunlc.baas.dao.SysMapper;
import com.yunlc.baas.model.ServiceLog;
import com.yunlc.baas.model.UserEx;
import com.yunlc.baas.service.SysService;

@Service
public class SysServiceImpl implements SysService {

    @Autowired
    private SysMapper mapper;

    @Override
    public UserEx selectUserByToken(String token) {
        return mapper.selectUserByToken(token);
    }

    @Override
    public UserEx selectUserByMobile(String mobile) {
        return mapper.selectUserByMobile(mobile);
    }

    @Override
    public void insertServiceLog(ServiceLog log) {
        mapper.insertServiceLog(log);
    }

}
