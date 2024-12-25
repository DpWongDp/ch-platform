package com.sn.platform.module.building.framework.rpc.config;

import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmProcessInstanceApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {
        AdminUserApi.class, DeviceApi.class, BpmInstanceBizApi.class, BpmTaskApi.class,
        BpmProcessInstanceApi.class, DeptApi.class, FileApi.class, SpaceApi.class
})
public class RpcConfiguration {
}
