package com.sn.platform.module.emergency.controller.admin.drilllogs.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 应急演练记录管理创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DrillLogsCreateReqVO extends DrillLogsBaseVO {

}
