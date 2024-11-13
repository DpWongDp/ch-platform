package com.sn.platform.module.assets.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * <h1>统一管理平台 api 配置属性</h1>
 * @author laona
 * @since 2024-11-13
 */
@Data
@Configuration
@ConfigurationProperties(value = "university.platform")
public class PlatformProperties {
    /**
     * url
     */
    private String baseUrl;
    /**
     * 客户端id
     */
    private String clientId;
    /**
     * 密钥
     */
    private String secureKey;
}
