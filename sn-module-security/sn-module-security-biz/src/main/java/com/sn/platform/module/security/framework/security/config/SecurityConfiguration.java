package com.sn.platform.module.security.framework.security.config;

import com.sn.platform.framework.security.config.AuthorizeRequestsCustomizer;
import com.sn.platform.framework.websocket.config.WebSocketProperties;
import com.sn.platform.module.security.enums.ApiConstants;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.config.annotation.web.configurers.ExpressionUrlAuthorizationConfigurer;

/**
 * security 模块的 Security 配置
 */
@Configuration(proxyBeanMethods = false, value = "eventSecurityConfiguration")
public class SecurityConfiguration {

    @Value("${spring.boot.admin.context-path:''}")
    private String adminSeverContextPath;

    @Resource
    private WebSocketProperties webSocketProperties;

    @Bean("eventAuthorizeRequestsCustomizer")
    public AuthorizeRequestsCustomizer authorizeRequestsCustomizer() {
        return new AuthorizeRequestsCustomizer() {

            @Override
            public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry registry) {
                // Swagger 接口文档
                registry.requestMatchers("/v3/api-docs/**").permitAll() // 元数据
                        .requestMatchers("/swagger-ui.html").permitAll(); // Swagger UI
                // Spring Boot Actuator 的安全配置
                registry.requestMatchers("/actuator").anonymous()
                        .requestMatchers("/actuator/**").anonymous();
                // Druid 监控
                registry.requestMatchers("/druid/**").anonymous();
                // Spring Boot Admin Server 的安全配置
                registry.requestMatchers(adminSeverContextPath).anonymous()
                        .requestMatchers(adminSeverContextPath + "/**").anonymous();
                // 文件读取
                registry.requestMatchers(buildAdminApi("/security/file/*/get/**")).permitAll();
                registry.requestMatchers(buildAdminApi("/security/videoMonitoring/monitoringPoint/getPreviewUrl")).permitAll();
                registry.requestMatchers(buildAdminApi("/security/alarm-security/yth-update-data")).permitAll();

                // websocket
                registry.requestMatchers(webSocketProperties.getPath()).permitAll();

                // TODO 芋艿：这个每个项目都需要重复配置，得捉摸有没通用的方案
                // RPC 服务的安全配置
                registry.requestMatchers(ApiConstants.PREFIX + "/**").permitAll();
            }

        };
    }

}
