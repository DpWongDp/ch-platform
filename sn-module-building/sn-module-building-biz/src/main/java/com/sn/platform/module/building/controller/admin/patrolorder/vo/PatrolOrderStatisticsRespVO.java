package com.sn.platform.module.building.controller.admin.patrolorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 资产巡更工单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PatrolOrderStatisticsRespVO {

    @Schema(description = "任务耗时", requiredMode = Schema.RequiredMode.REQUIRED, example = "27188")
    @ExcelProperty("任务耗时")
    private Long taskTime;

    @Schema(description = "资产总数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产总数")
    private Integer assetsTotal;

    @Schema(description = "正常", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("正常")
    private Integer assetsNormal;
    @Schema(description = "待巡更资产")
    @ExcelProperty("待巡更资产")
    private Integer pendingPatrolAssetsTotal;
    @Schema(description = "异常")
    @ExcelProperty("异常")
    private Integer assetsAbnormal;
}