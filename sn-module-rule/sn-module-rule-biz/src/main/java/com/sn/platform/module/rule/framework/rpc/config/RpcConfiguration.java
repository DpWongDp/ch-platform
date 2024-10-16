package com.sn.platform.module.rule.framework.rpc.config;

import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {
        AdminUserApi.class, SecurityApi.class, DeviceApi.class
})
public class RpcConfiguration {
}
