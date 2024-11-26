package com.sn.platform.module.emergency.framework.rpc.config;

import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {DictDataApi.class, AdminUserApi.class,FileApi.class, DeptApi.class})
public class RpcConfiguration {
}
