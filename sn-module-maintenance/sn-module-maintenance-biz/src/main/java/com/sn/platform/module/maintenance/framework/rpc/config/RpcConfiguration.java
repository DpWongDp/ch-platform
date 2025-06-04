package com.sn.platform.module.maintenance.framework.rpc.config;

import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.PostApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {
        DictDataApi.class, AdminUserApi.class, DeviceApi.class, ProductCategoryApi.class, BpmInstanceBizApi.class,
        BpmTaskApi.class, DeptApi.class, SpaceApi.class, PostApi.class, NotifyMessageSendApi.class, SecurityApi.class
})
public class RpcConfiguration {
}
