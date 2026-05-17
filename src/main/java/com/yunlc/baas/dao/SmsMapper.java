package com.yunlc.baas.dao;

import org.apache.ibatis.annotations.Mapper;

import com.yunlc.baas.model.SmsInfo;

@Mapper
public interface SmsMapper {

    void insertSmsInfo(SmsInfo info);

    int updateSmsInfo(SmsInfo smsInfo);
    
}
