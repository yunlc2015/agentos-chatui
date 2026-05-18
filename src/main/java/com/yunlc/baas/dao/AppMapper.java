package com.yunlc.baas.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.yunlc.baas.model.AppDevice;
import com.yunlc.baas.model.AppProject;
import com.yunlc.baas.model.AppVersion;
import com.yunlc.baas.model.HwApp;

@Repository
public interface AppMapper {

    AppVersion selectAppVersionLatestByProductId(
        @Param("appId")int appId,
        @Param("productId")int productId);

    AppVersion selectAppVersionByVersion(
        @Param("appId")int appId,
        @Param("productId")int productId, 
        @Param("version")String version);

    AppDevice selectAppDeviceByClientId(
        @Param("appId")int appId, 
        @Param("productId")int productId, 
        @Param("clientId")String clientId,
        @Param("version")String version
    );

    void insertAppDevice(AppDevice inst);

    HwApp selectHwAppByAppId(
        @Param("appId")String appId);

    AppProject selectAppProjectBySerialno(
        @Param("appId")int appId, 
        @Param("productId")int productId, 
        @Param("serialno")String serialno);

    AppProject selectAppProjectBySerialno2(
        @Param("serialno")String serialno);

    void insertAppProject(AppProject project);

    void updateAppDeviceLeast(
        @Param("appId")int appId, 
        @Param("productId")int productId, 
        @Param("clientId")String clientId);
    
    AppProject selectAppProjectByAppIdAndClientId(
        @Param("appId")int appId,
        @Param("clientId")String clientId);

}
