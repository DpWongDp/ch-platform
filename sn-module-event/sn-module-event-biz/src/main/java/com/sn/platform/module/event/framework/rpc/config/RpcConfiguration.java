package com.sn.platform.module.event.framework.rpc.config;

import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmProcessInstanceApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.emergency.api.emergency.EmergencyApi;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.PostApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.permission.RoleApi;
import com.sn.platform.module.system.api.sms.SmsSendApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {
        RoleApi.class, BpmProcessInstanceApi.class, PostApi.class, AdminUserApi.class, SmsSendApi.class,
        DictDataApi.class, FileApi.class, BpmTaskApi.class, BpmInstanceBizApi.class, DeptApi.class,
        SecurityApi.class, EmergencyApi.class
})
public class RpcConfiguration {
}
