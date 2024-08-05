package com.sn.platform.module.risk.controller.admin.inspectplantask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 检查计划任务 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectPlanTaskRespVO extends InspectPlanTaskBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25964")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
