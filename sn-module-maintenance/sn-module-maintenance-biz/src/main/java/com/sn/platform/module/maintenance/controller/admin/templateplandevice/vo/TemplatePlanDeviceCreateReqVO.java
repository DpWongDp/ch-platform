package com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 保养计划关联设备创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplatePlanDeviceCreateReqVO extends TemplatePlanDeviceBaseVO {

}
