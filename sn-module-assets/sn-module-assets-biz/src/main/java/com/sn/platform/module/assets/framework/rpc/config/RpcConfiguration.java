package com.sn.platform.module.assets.framework.rpc.config;

import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.energy.api.metering.MeteringApi;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.infra.api.websocket.WebSocketSenderApi;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {AdminUserApi.class, FileApi.class, SpaceApi.class, ProductCategoryApi.class,
        DeviceApi.class, WebSocketSenderApi.class, MeteringApi.class,
        SecurityApi.class})
public class RpcConfiguration {
}
