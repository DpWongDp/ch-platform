package com.sn.platform.module.building.controller.admin.checkeventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 盘点告警信息管理新增/修改 Request VO")
@Data
public class CheckEventAlarmSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20192")
    private Long id;

    @Schema(description = "任务编号")
    private String orderCode;

    @Schema(description = "任务名称", example = "芋艿")
    private String orderName;

    @Schema(description = "告警时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "告警时间不能为空")
    private LocalDateTime alarmTime;

    @Schema(description = "盘点时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "盘点时间不能为空")
    private LocalDateTime keepWatchTime;

    @Schema(description = "告警内容")
    private String alarmContent;

    @Schema(description = "告警工单状态", example = "1")
    private Integer status;

    @Schema(description = "资产编号")
    private String assetNumber;

    @Schema(description = "资产名称", example = "王五")
    private String assetName;

    @Schema(description = "处理人")
    private String handleUser;

    @Schema(description = "处理人电话")
    private String handlePhone;

    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    private String handleUrl;

    @Schema(description = "说明")
    private String handleRemarks;

}