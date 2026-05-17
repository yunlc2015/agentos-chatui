package com.yunlc.baas.service;

import com.yunlc.baas.model.SmsInfo;

public interface SmsService {

    void insertSmsInfo(SmsInfo info);

    int updateSmsInfo(SmsInfo info);
    
}
