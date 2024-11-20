package com.sn.platform.module.system.config;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 云企库属性
 *
 * @author zero.lu
 * @since 2021/10/18
 */
@ConfigurationProperties("pai.cloud-ent-db")
@Component("cloudProperties")
@Getter
@Setter
public class CloudProperties {
    /**
     * 全局启用开关
     */
    private boolean enable = false;
    private String uri = "http://192.168.121.215:81/auth-api/oauth/token";
    private String grantType = "client_credentials";
    private String username;
    private String password;
    private String dbUri = "http://link.flyrise.cn/cloud-enterprisedb-api/v2";
    private int readTimeout = 100000;
    private String clientId = "kxcinterface";
    private String clientSecret = "U2FsdGVkX19yk4mhZKk261ufeD0g955Niw5NLoYHoAc=";
    private static final String ENC = "ENC(";

    /**使用的业务平台*/
    private String businessPlatform ;
    /**
     * 使用的业务平台，需要的头信息
     * **/
    private List<String>  businessPlatformHeaders = new ArrayList<>() ;
    /**uri对应数据，用逗号分隔 uri-relation-list
     * 示例： /analysis/getEntByRegLocation,/hw_dataservice/dataservice/api/feiqi-cloud/enterinfo
     * 说明：第一个值是代码中写死的，第二个是第三方代理云企库的uri*/
    private List<String> uriRelationList = new ArrayList<>();
}