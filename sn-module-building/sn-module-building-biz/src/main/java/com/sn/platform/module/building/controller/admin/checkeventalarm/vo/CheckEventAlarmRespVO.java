package com.sn.platform.module.building.controller.admin.checkeventalarm.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 盘点告警信息管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CheckEventAlarmRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20192")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "任务编号")
    @ExcelProperty("任务编号")
    private String orderCode;
    @Schema(description = "告警编号")
    @ExcelProperty("告警编号")
    private String alarmCode;
    @Schema(description = "盘点人名字")
    @ExcelProperty("盘点人名字")
    private String checkUserName;
    @Schema(description = "任务名称", example = "芋艿")
    @ExcelProperty("任务名称")
    private String orderName;

    @Schema(description = "告警时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("告警时间")
    private LocalDateTime alarmTime;

    @Schema(description = "盘点时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("盘点时间")
    private LocalDateTime keepWatchTime;

    @Schema(description = "告警内容")
    @ExcelProperty("告警内容")
    private String alarmContent;

    @Schema(description = "告警工单状态", example = "1")
    @ExcelProperty("告警工单状态")
    private String status;

    @Schema(description = "资产编号")
    @ExcelProperty("资产编号")
    private String assetNumber;

    @Schema(description = "资产名称", example = "王五")
    @ExcelProperty("资产名称")
    private String assetName;

    @Schema(description = "处理人")
    @ExcelProperty("处理人")
    private String handleUser;
    /**
     * 处理人名字
     */
    @Schema(description = "处理人名字")
    @ExcelProperty("处理人名字")
    private String handleUserName;
    @Schema(description = "处理人电话")
    @ExcelProperty("处理人电话")
    private String handlePhone;

    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    @ExcelProperty("处理图片URL")
    private String handleUrl;

    @Schema(description = "说明")
    @ExcelProperty("说明")
    private String handleRemarks;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}