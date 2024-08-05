package com.sn.platform.module.emergency.controller.admin.drilllogs.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 应急演练记录管理 Response VO")
@Data
@ToString(callSuper = true)
public class DrillLogsCountByTimeRespVO {
    @Schema(description = "总数")
    private int total;
    @Schema(description = "同比")
    private Double compares;
    @Schema(description = "未发布总数")
    private Long unpublishedTotal;
    @Schema(description = "已发布总数")
    private Long publishedTotal;
}
