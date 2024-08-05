package com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 报修工单评价管理创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RepairEvaluationCreateReqVO extends RepairEvaluationBaseVO {

}
