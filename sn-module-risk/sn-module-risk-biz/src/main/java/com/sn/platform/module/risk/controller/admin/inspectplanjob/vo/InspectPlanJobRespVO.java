package com.sn.platform.module.risk.controller.admin.inspectplanjob.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 检查计划定时任务 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectPlanJobRespVO extends InspectPlanJobBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "32232")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
