package com.sn.platform.module.system.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 同步组织架构配置类
 * @date 2024/10/8
 */
@Data
@Component
@ConfigurationProperties(prefix = "fly-rise.framework")
public class FlyRiseFrameWorkProperties {

    /**
     * 集团编码
     */
    private String code;

    @Data
    @Component
    @ConfigurationProperties(prefix = "fly-rise.framework.url")
    public static class Url {
        /**
         * 前缀地址
         */
        private String baseUrl;

        /**
         * 获取集团信息地址
         */
        private String groupUrl;

        /**
         * 获取租户的第三方id地址
         */
        private String tenantUrl;

        /**
         * 获取部门信息地址
         */
        private String deptUrl;

        /**
         * 获取角色信息地址
         */
        private String roleUrl;

        /**
         * 获取用户信息地址
         */
        private String userUrl;
    }

    @Data
    @Component
    @ConfigurationProperties("fly-rise.framework.user")
    public static class User {

        /**
         * 用户默认密码
         */
        private String defaultPassword;

    }

}
