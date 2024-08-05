package com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 报修工单评价管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RepairEvaluationRespVO extends RepairEvaluationBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "18546")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
