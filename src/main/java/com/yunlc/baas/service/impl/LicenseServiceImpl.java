package com.yunlc.baas.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yunlc.baas.dao.LicenseMapper;
import com.yunlc.baas.model.License;
import com.yunlc.baas.service.LicenseService;

@Service
public class LicenseServiceImpl implements LicenseService {

    @Autowired
    private LicenseMapper mapper;

    @Override
    public License selectLicenseBySn(String sn) {
        return mapper.selectLicenseBySn(sn);
    }

    @Override
    public License selectLicenseByAccessKeyId(String keyId) {
        return mapper.selectLicenseByAccessKeyId(keyId);
    }

    @Override
    public int updateLicenseForDecSmsNum(int licId) {
        return mapper.updateLicenseForDecSmsNum(licId);
    }
}
