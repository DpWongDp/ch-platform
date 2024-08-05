package com.sn.platform.module.cockpit.framework.rpc.config;

import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.DeviceLowCarbonApi;
import com.sn.platform.module.assets.api.device.DeviceOverviewApi;
import com.sn.platform.module.bpm.api.task.BpmProcessInstanceApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.emergency.api.emergency.EmergencyApi;
import com.sn.platform.module.energy.api.metering.MeteringApi;
import com.sn.platform.module.energy.api.metering.MeteringOverviewApi;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.knowl.api.traininfo.TrainInfoApi;
import com.sn.platform.module.maintenance.api.rotaduty.MaintenanceApi;
import com.sn.platform.module.risk.api.casualphoto.CasualPhotoApi;
import com.sn.platform.module.risk.api.inspectproject.InspectProjectApi;
import com.sn.platform.module.risk.api.inspectrecord.InspectRecordApi;
import com.sn.platform.module.risk.api.riskinfo.RiskInfoApi;
import com.sn.platform.module.risk.api.vulnerabilityhandling.VulnerabilityHandlingApi;
import com.sn.platform.module.risk.api.vulnerabilityrecord.VulnerabilityRecordApi;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.system.api.dept.PostApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.permission.RoleApi;
import com.sn.platform.module.system.api.sms.SmsSendApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {
        RoleApi.class, BpmProcessInstanceApi.class, PostApi.class, AdminUserApi.class,
        SmsSendApi.class, DictDataApi.class, FileApi.class, BpmTaskApi.class, DeviceApi.class, SecurityApi.class,
        CasualPhotoApi.class, InspectProjectApi.class, InspectRecordApi.class, VulnerabilityHandlingApi.class,
        VulnerabilityRecordApi.class, RiskInfoApi.class, DeviceLowCarbonApi.class, MeteringOverviewApi.class,
        DeviceOverviewApi.class, TrainInfoApi.class, EmergencyApi.class, CenterOrderApi.class, MaintenanceApi.class, MeteringApi.class
})
public class RpcConfiguration {
}
