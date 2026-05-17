package com.yunlc.wss.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan({
        "com.yunlc.baas.dao"
})
public class MyBatisConfig {

}
