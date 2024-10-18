package com.sn.platform.module.system.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 飞企认证/同步配置
 * @author LLD
 * @date 2024/9/23
 **/
@Data
@Component
@ConfigurationProperties(prefix = "fly-rise.auth")
public class FlyRiseAuthProperties {

    /**
     * 基础请求路径(最后没有斜杠)
     */
    private String baseUrl;

    /**
     * 根据token获取当前用户的用户信息
     */
    private String getUserInfo = "/operate-api/bench/v1/userInfo";
}
