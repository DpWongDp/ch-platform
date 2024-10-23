package com.sn.platform.framework.tenant.core.aop;

import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 多租户的 Aspect，基于 {@link MultiTenant} 注解实现，用于一些全局的逻辑。
 * 在执行DB交互时，带上本租户及其子租户信息
 * @date 2024/10/22
 */

@Aspect
@Slf4j
public class MultiTenantAspect {

    @Around("@annotation(multiTenant)")
    public Object around(ProceedingJoinPoint joinPoint, MultiTenant multiTenant) throws Throwable {
        Boolean oldMultiple = TenantContextHolder.isMultiple();
        try {
            TenantContextHolder.setMultiple(true);
            // 执行逻辑
            return joinPoint.proceed();
        } finally {
            TenantContextHolder.setMultiple(oldMultiple);
        }
    }
}
