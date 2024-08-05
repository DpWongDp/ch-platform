package com.sn.platform.framework.errorcode.config;

import com.sn.platform.framework.errorcode.core.generator.ErrorCodeAutoGenerator;
import com.sn.platform.framework.errorcode.core.generator.ErrorCodeAutoGeneratorImpl;
import com.sn.platform.framework.errorcode.core.loader.ErrorCodeLoader;
import com.sn.platform.framework.errorcode.core.loader.ErrorCodeLoaderImpl;
import com.sn.platform.module.system.api.errorcode.ErrorCodeApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 错误码配置类
 *
 * @author ""
 */
@AutoConfiguration
@ConditionalOnProperty(prefix = "sn.error-code", value = "enable", matchIfMissing = true) // 允许使用 sn.error-code.enable=false 禁用访问日志
@EnableConfigurationProperties(ErrorCodeProperties.class)
@EnableScheduling // 开启调度任务的功能，因为 ErrorCodeRemoteLoader 通过定时刷新错误码
public class SnErrorCodeAutoConfiguration {

    @Bean
    public ErrorCodeAutoGenerator errorCodeAutoGenerator(@Value("${spring.application.name}") String applicationName,
                                                         ErrorCodeProperties errorCodeProperties,
                                                         ErrorCodeApi errorCodeApi) {
        return new ErrorCodeAutoGeneratorImpl(applicationName, errorCodeProperties.getConstantsClassList(), errorCodeApi);
    }

    @Bean
    public ErrorCodeLoader errorCodeLoader(@Value("${spring.application.name}") String applicationName,
                                           ErrorCodeApi errorCodeApi) {
        return new ErrorCodeLoaderImpl(applicationName, errorCodeApi);
    }

}
