package com.yunlc.baas.service;

import com.yunlc.baas.model.AppDevice;
import com.yunlc.baas.model.AppProject;
import com.yunlc.baas.model.AppVersion;
import com.yunlc.baas.model.HwApp;

public interface AppService {

    HwApp selectHwAppByAppId(String appId);
    
    AppVersion selectAppVersionLatestByProductId(int appId, int productId);

    AppVersion selectAppVersionByVersion(int appId, int productId, String version);

    AppDevice selectAppDeviceByClientId(int appId, int productId, String clientId, String version);

    void insertAppDevice(AppDevice inst);
    
    //AppProject selectAppProjectBySerialno(int appId, int productId, String serialno);
    
    void insertAppProject(AppProject project);

    AppProject selectAppProjectByAppIdAndClientId(int appId, String clientId);

    AppProject selectAppProjectBySerialno2(String serialno);

}
