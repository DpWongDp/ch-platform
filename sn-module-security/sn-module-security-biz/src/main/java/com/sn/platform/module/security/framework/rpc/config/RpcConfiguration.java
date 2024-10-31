package com.sn.platform.module.security.framework.rpc.config;

import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmProcessInstanceApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.energy.api.metering.MeteringApi;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.security.api.logger.ApiAccessLogApi;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.PostApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.permission.RoleApi;
import com.sn.platform.module.system.api.sms.SmsSendApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {RoleApi.class, BpmProcessInstanceApi.class, PostApi.class, AdminUserApi.class,
        SmsSendApi.class, DictDataApi.class, FileApi.class, BpmInstanceBizApi.class , BpmTaskApi.class,
        ApiAccessLogApi.class, NotifyMessageSendApi.class, SecurityApi.class, CenterOrderApi.class, DeptApi.class, DeviceApi.class, MeteringApi.class})
public class RpcConfiguration {
}
