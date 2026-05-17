package com.yunlc.lipotes;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yunlc.JsonResult;
import com.yunlc.PageList;
import com.yunlc.wss.config.AppConfig;
import com.yunlc.baas.model.AppCategory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;

import java.util.List;

public class BaseService {

    private static final Logger log = LoggerFactory.getLogger(BaseService.class);

    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private ObjectMapper jsonMapper;
    @Autowired
    private AppConfig config;

    private String getBaseService() {
        if ("dev".equalsIgnoreCase(config.getActiveProfile())) {
            return "www.yunlc.com.cn/base";
        }
        return config.getBaseService();
    }

//    public JsonResult<List<AppCategory>> appCategoryList() {
//        try {
//            String response = restTemplate.getForObject("http://" + getBaseService() + "/service/appcategory/list", String.class);
//            JavaType javaType1 = jsonMapper.getTypeFactory().constructParametricType(List.class, AppCategory.class);
//            JavaType javaType2 = jsonMapper.getTypeFactory().constructParametricType(JsonResult.class, javaType1);
//
//            return jsonMapper.readValue(response, javaType2);
//        } catch (Exception ex) {
//            log.error(ex.getMessage(), ex);
//            return JsonResult.fail(1000, ex.getMessage());
//        }
//    }

//    public JsonResult<PageList<Application>> applicationList(String grantScope, String category, String keyword, int state, int pageNo, int pageSize) {
//        try {
//            String response = restTemplate.getForObject("http://" + getBaseService() + "/service/application/list?scope=" +
//                    grantScope + "&category=" + category + "&keyword=" + keyword + "&state=" + state + "&pageno=" + pageNo + "&pagesize=" + pageSize, String.class);
//            JavaType javaType1 = jsonMapper.getTypeFactory().constructParametricType(PageList.class, Application.class);
//            JavaType javaType2 = jsonMapper.getTypeFactory().constructParametricType(JsonResult.class, javaType1);
//
//            return jsonMapper.readValue(response, javaType2);
//        } catch (Exception ex) {
//            log.error(ex.getMessage(), ex);
//            return JsonResult.fail(1000, ex.getMessage());
//        }
//    }

    public JsonResult<Application> applicationGetByAppId(String appId) {
        try {
            String response = restTemplate.getForObject("http://" + getBaseService() + "/service/application/getbyappid?appid=" + appId, String.class);
            JavaType javaType2 = jsonMapper.getTypeFactory().constructParametricType(JsonResult.class, Application.class);

            return jsonMapper.readValue(response, javaType2);
        } catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            return JsonResult.fail(1000, ex.getMessage());
        }
    }

    public JsonResult<List<AppVersion>> appVersionListByAppId(String appId) {
        try {
            String response = restTemplate.getForObject("http://" + getBaseService() + "/service/appversion/listbyappid?appid=" +
                    appId, String.class);
            JavaType javaType1 = jsonMapper.getTypeFactory().constructParametricType(List.class, AppVersion.class);
            JavaType javaType2 = jsonMapper.getTypeFactory().constructParametricType(JsonResult.class, javaType1);

            return jsonMapper.readValue(response, javaType2);
        } catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            return JsonResult.fail(1000, ex.getMessage());
        }
    }

    public JsonResult<AppVersion> appVersionGetByVersion(String appId, String version) {
        try {
            String response = restTemplate.getForObject("http://" + getBaseService() + "/service/appversion/getbyversion?appid=" +
                    appId + "&version=" + version, String.class);
            JavaType javaType2 = jsonMapper.getTypeFactory().constructParametricType(JsonResult.class, AppVersion.class);

            return jsonMapper.readValue(response, javaType2);
        } catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            return JsonResult.fail(1000, ex.getMessage());
        }
    }

    public JsonResult<User> userGetById(int userId) {
        try {
            String response = restTemplate.getForObject("http://" + getBaseService() + "/service/user/get?id=" + userId, String.class);
            JavaType javaType2 = jsonMapper.getTypeFactory().constructParametricType(JsonResult.class, User.class);

            return jsonMapper.readValue(response, javaType2);
        } catch (Exception ex) {
            log.error(ex.getMessage(), ex);
            return JsonResult.fail(1000, ex.getMessage());
        }
    }
}
