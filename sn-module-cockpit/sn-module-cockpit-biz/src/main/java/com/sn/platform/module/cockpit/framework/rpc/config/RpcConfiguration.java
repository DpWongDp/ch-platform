package com.sn.platform.module.cockpit.framework.rpc.config;

import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.DeviceOverviewApi;
import com.sn.platform.module.assets.api.product.ProductApi;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.building.api.meeting.AccountApi;
import com.sn.platform.module.building.api.meeting.MeetingApi;
import com.sn.platform.module.energy.api.metering.EnergyCockpitApi;
import com.sn.platform.module.energy.api.metering.MeteringApi;
import com.sn.platform.module.energy.api.metering.MeteringOverviewApi;
import com.sn.platform.module.maintenance.api.patrolorder.PatrolOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.templateorder.TemplateOrderApi;
import com.sn.platform.module.security.api.appointment.VisitorAppointmentReportApi;
import com.sn.platform.module.security.api.parking.ParkingReportApi;
import com.sn.platform.module.security.api.personnelaccess.PersonnelAccessReportApi;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.visitrecord.VisitRecordReportApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {
        RepairOrderApi.class, PatrolOrderApi.class, TemplateOrderApi.class, ProductCategoryApi.class,
        MeteringOverviewApi.class, SecurityApi.class, DeviceApi.class, SpaceApi.class, PersonnelAccessReportApi.class,
        DeviceOverviewApi.class, VisitRecordReportApi.class, ParkingReportApi.class, VisitorAppointmentReportApi.class,
        RepairOrderApi.class, MeetingApi.class, EnergyCockpitApi.class, ProductApi.class, MeteringApi.class, AccountApi.class
})
public class RpcConfiguration {
}
