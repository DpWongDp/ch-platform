package com.sn.platform.module.rules.controller.admin.devicerulebind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 设备规则绑定关系创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceRuleBindCreateReqVO extends DeviceRuleBindBaseVO {

}
