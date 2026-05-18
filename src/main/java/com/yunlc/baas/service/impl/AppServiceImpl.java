package com.yunlc.baas.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yunlc.baas.dao.AppMapper;
import com.yunlc.baas.model.AppDevice;
import com.yunlc.baas.model.AppProject;
import com.yunlc.baas.model.AppVersion;
import com.yunlc.baas.model.HwApp;
import com.yunlc.baas.service.AppService;

@Service
public class AppServiceImpl implements AppService {

    @Autowired
    private AppMapper mapper;

    @Override
    public AppVersion selectAppVersionLatestByProductId(int appId, int productId) {
        return mapper.selectAppVersionLatestByProductId(appId, productId);
    }

    @Override
    public AppVersion selectAppVersionByVersion(int appId, int productId, String version) {
        return mapper.selectAppVersionByVersion(appId, productId, version);
    }

    @Override
    public AppDevice selectAppDeviceByClientId(int appId, int productId, String clientId, String version) {
        return mapper.selectAppDeviceByClientId(appId, productId, clientId, version);
    }

    @Transactional
    @Override
    public void insertAppDevice(AppDevice inst) {
        mapper.updateAppDeviceLeast(inst.getAppId(), inst.getProductId(), inst.getClientId());
        inst.setLeast(1);
        mapper.insertAppDevice(inst);
    }

    @Override
    public HwApp selectHwAppByAppId(String appId) {
        return mapper.selectHwAppByAppId(appId);
    }

    @Override
    public void insertAppProject(AppProject project) {
        mapper.insertAppProject(project);
    }
    
    @Override
    public AppProject selectAppProjectByAppIdAndClientId(int appId, String clientId) {
        return mapper.selectAppProjectByAppIdAndClientId(appId, clientId);
    }

    @Override
    public AppProject selectAppProjectBySerialno2(String serialno) {
        return mapper.selectAppProjectBySerialno2(serialno);
    }
}
