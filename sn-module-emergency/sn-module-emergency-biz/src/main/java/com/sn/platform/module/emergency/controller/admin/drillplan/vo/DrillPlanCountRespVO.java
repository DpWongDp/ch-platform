package com.sn.platform.module.emergency.controller.admin.drillplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 应急演练计划管理 Response VO")
@Data
@ToString(callSuper = true)
public class DrillPlanCountRespVO {


    @Schema(description = "总数")
    private Long total;
    @Schema(description = "已筛选总数")
    private Long filteredTotal;
    @Schema(description = "未发布总数")
    private Long unpublishedTotal;
    @Schema(description = "已发布总数")
    private Long publishedTotal;

}
