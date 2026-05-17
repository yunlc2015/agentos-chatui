package com.yunlc.baas.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.yunlc.baas.model.License;

@Repository
public interface LicenseMapper {

    License selectLicenseByAccessKeyId(
            @Param("keyId") String keyId);

    License selectLicenseBySn(
            @Param("sn") String sn);

        int updateLicenseForDecSmsNum(@Param("id")int id);
        
}
