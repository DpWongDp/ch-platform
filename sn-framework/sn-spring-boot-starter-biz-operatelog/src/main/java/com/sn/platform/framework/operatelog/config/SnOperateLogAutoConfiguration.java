package com.sn.platform.framework.operatelog.config;

import com.sn.platform.framework.operatelog.core.aop.OperateLogAspect;
import com.sn.platform.framework.operatelog.core.service.OperateLogFrameworkService;
import com.sn.platform.framework.operatelog.core.service.OperateLogFrameworkServiceImpl;
import com.sn.platform.module.system.api.logger.OperateLogApi;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class SnOperateLogAutoConfiguration {

    @Bean
    public OperateLogAspect operateLogAspect() {
        return new OperateLogAspect();
    }

    @Bean
    public OperateLogFrameworkService operateLogFrameworkService(OperateLogApi operateLogApi) {
        return new OperateLogFrameworkServiceImpl(operateLogApi);
    }

}
