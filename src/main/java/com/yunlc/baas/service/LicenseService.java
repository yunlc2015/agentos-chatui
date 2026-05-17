package com.yunlc.baas.service;

import com.yunlc.baas.model.License;

public interface LicenseService {
    License selectLicenseBySn(String sn );

    License selectLicenseByAccessKeyId(String keyId );

    int updateLicenseForDecSmsNum(int licId);
}
