package com.sn.platform.module.risk.controller.admin.inspectplanbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 安全检查计划&检查项目关系创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectPlanBindCreateReqVO extends InspectPlanBindBaseVO {

}
