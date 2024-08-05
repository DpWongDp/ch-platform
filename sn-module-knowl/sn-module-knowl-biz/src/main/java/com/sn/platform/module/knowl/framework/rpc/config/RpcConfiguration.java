package com.sn.platform.module.knowl.framework.rpc.config;

import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.ferry.api.datasync.DataSyncApi;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.risk.api.vulnerabilitytype.VulnerabilityTypeApi;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.PostApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {AdminUserApi.class, FileApi.class, DictDataApi.class, DeptApi.class,
        DataSyncApi.class, CenterOrderApi.class, VulnerabilityTypeApi.class, NotifyMessageSendApi.class,
        PostApi.class})
public class RpcConfiguration {
}
