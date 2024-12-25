package com.sn.platform.module.building.controller.admin.patrolplandevice.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产计划设备 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PatrolPlanDeviceRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8567")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "计划编号", example = "12564")
    @ExcelProperty("计划编号")
    private Long planId;

    @Schema(description = "巡更资产id", requiredMode = Schema.RequiredMode.REQUIRED, example = "29890")
    @ExcelProperty("巡更资产id")
    private String propertyId;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}