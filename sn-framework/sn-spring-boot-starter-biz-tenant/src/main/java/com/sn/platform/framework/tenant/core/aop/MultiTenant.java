package com.sn.platform.framework.tenant.core.aop;

import java.lang.annotation.*;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 多租户注解
 * 被标记的方法在与DB交互时，会带上它自己及其子租户的信息
 * @date 2024/10/22
 */

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface MultiTenant {
}
