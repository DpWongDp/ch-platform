package com.sn.platform.module.building.controller.admin.checkeventalarm.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 盘点告警导出信息管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CheckEventAlarmExcelRespVO {

    @Schema(description = "告警编号")
    @ExcelProperty("告警编号")
    private String alarmCode;

    @Schema(description = "资产编号")
    @ExcelProperty("资产编号")
    private String assetNumber;

    @Schema(description = "资产名称", example = "王五")
    @ExcelProperty("资产名称")
    private String assetName;

    @Schema(description = "告警时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("告警时间")
    private LocalDateTime alarmTime;

    @Schema(description = "告警内容")
    @ExcelProperty("告警内容")
    private String alarmContent;

    @Schema(description = "状态", example = "1")
    @ExcelProperty("状态")
    private String statusName;
}