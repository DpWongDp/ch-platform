package com.sn.platform.module.risk.controller.admin.gradedcontrol.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 风险分级管控 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GradedControlRespVO extends GradedControlBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2498")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
