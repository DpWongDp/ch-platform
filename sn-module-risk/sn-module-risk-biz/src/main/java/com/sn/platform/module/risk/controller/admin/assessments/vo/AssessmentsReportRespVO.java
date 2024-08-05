package com.sn.platform.module.risk.controller.admin.assessments.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 风险研判库报告 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessmentsReportRespVO extends AssessmentsReportBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19673")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    
    @Schema(description = "更新")
    private LocalDateTime updateTime;

}
