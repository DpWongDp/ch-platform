package com.sn.platform.module.risk.controller.admin.gradedcontrol.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 风险分级管控创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GradedControlCreateReqVO extends GradedControlBaseVO {

}
