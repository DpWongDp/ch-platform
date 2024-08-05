package com.sn.platform.module.assets.controller.admin.devicemodelhis.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 设备统计 Response VO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceModelHisStatisticRespVO {

    @Schema(description = "今天在线时间")
    private Integer runDate;

    @Schema(description = "昨天在线时间")
    private Integer runYesterDate;

    @Schema(description = "运行时长日环比")
    private BigDecimal runDateCompare;

    @Schema(description = "今天工作时间")
    private Integer workDate;

    @Schema(description = "昨天工作时间")
    private Integer workYesterDate;

    @Schema(description = "工作环比")
    private BigDecimal workDateCompare;

    @Schema(description = "今天故障时间")
    private Integer faultDate;

    @Schema(description = "昨天故障时间")
    private Integer faultYesterDate;

    @Schema(description = "故障环比")
    private BigDecimal faultDateCompare;

    @Schema(description = "今日稼动率")
    private BigDecimal utilizationRateDate;

    @Schema(description = "昨天稼动率")
    private BigDecimal utilizationRateYesterDate;

    @Schema(description = "稼动率环比")
    private BigDecimal utilizationRateDateCompare;

    @Schema(description = "今日故障率")
    private BigDecimal failureRateDate;

    @Schema(description = "昨天故障率")
    private BigDecimal failureRateYesterDate;

    @Schema(description = "故障率环比")
    private BigDecimal failureRateDateCompare;
}
