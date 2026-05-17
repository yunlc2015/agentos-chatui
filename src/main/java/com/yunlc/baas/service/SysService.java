package com.yunlc.baas.service;

import com.yunlc.baas.model.ServiceLog;
import com.yunlc.baas.model.UserEx;

public interface SysService {

    UserEx selectUserByToken(String token);

    void insertServiceLog(ServiceLog log);

    UserEx selectUserByMobile(String mobile);

}
