package com.sn.platform.module.building.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产类型信息管理新增/修改 Request VO")
@Data
public class EventAlarmSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "14549")
    private Long id;

    @Schema(description = "任务编号")
    private String orderCode;

    @Schema(description = "任务名称", example = "王五")
    private String orderName;

    @Schema(description = "告警类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer alarmType;

    @Schema(description = "告警时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime alarmTime;

    @Schema(description = "告警等级", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer alarmLevel;

    @Schema(description = "巡更时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime keepWatchTime;

    @Schema(description = "抓拍时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime snapTime;

    @Schema(description = "汇报时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime reportTime;

    @Schema(description = "汇报人")
    private String reportUser;

    @Schema(description = "告警内容")
    private String alarmContent;

    @Schema(description = "抓拍图片")
    private String snapPicture;

    @Schema(description = "告警工单状态", example = "1")
    private String status;

    @Schema(description = "资产编号")
    private String assetNumber;

    @Schema(description = "资产名称", example = "张三")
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