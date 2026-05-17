package com.yunlc.baas.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yunlc.baas.dao.SmsMapper;
import com.yunlc.baas.model.SmsInfo;
import com.yunlc.baas.service.SmsService;

@Service
public class SmsServiceImpl implements SmsService {

    @Autowired
    private SmsMapper smsMapper;

    @Override
    public void insertSmsInfo(SmsInfo info) {
        smsMapper.insertSmsInfo(info);
    }

    @Override
    public int updateSmsInfo(SmsInfo smsInfo) {
        return smsMapper.updateSmsInfo(smsInfo);
    }

}
