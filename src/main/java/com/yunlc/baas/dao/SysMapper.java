package com.yunlc.baas.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.yunlc.baas.model.ServiceLog;
import com.yunlc.baas.model.UserEx;

@Repository
public interface SysMapper {

    UserEx selectUserByToken(
        @Param("token")String token);

    void insertServiceLog(ServiceLog log);

    UserEx selectUserByMobile(
        @Param("mobile")String mobile);

}
