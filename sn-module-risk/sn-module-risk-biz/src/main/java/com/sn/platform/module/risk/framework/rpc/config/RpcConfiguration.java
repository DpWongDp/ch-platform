package com.sn.platform.module.risk.framework.rpc.config;

import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmProcessInstanceApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {
        AdminUserApi.class, BpmProcessInstanceApi.class,
        BpmInstanceBizApi.class, BpmTaskApi.class,
        CenterOrderApi.class,
        DeptApi.class, DictDataApi.class, DeviceApi.class,
        NotifyMessageSendApi.class
})
public class RpcConfiguration {
}
