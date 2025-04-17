package com.sn.platform.module.cockpit.framework.security.config;

import com.sn.platform.framework.common.enums.WebFilterOrderEnum;
import com.sn.platform.module.cockpit.framework.security.filter.BimTenantContextWebFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class BimTenantAutoConfiguration {

    // ========== BIM过滤器 ==========
    @Bean
    public FilterRegistrationBean<BimTenantContextWebFilter> bimTenantContextWebFilter() {
        FilterRegistrationBean<BimTenantContextWebFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new BimTenantContextWebFilter());
        registrationBean.setOrder(WebFilterOrderEnum.TENANT_CONTEXT_FILTER);
        return registrationBean;
    }

}
