package com.sn.platform.module.energy.framework.rpc.config;

import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.product.ProductApi;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.productplan.ProductPlanApi;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {
        DictDataApi.class, AdminUserApi.class, FileApi.class, DeptApi.class, DeviceApi.class,
        SpaceApi.class, ProductPlanApi.class, ProductCategoryApi.class, ProductApi.class,
        TenantApi.class
})
public class RpcConfiguration {
}
