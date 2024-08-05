package com.sn.platform.module.energy.controller.admin.warningthreshold.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 预警阈值创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarningThresholdCreateReqVO extends WarningThresholdBaseVO {

}
