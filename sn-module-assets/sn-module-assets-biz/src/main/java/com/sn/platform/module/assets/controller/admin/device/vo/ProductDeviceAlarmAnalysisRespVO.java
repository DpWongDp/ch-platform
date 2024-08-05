package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 设备告警统计返回 Response VO")
@Data
@ToString(callSuper = true)
public class ProductDeviceAlarmAnalysisRespVO {
    @Schema(description = "告警总数")
    private Long alarmTotal;
    @Schema(description = "昨天告警总数")
    private Long yesterAlarmTotal;
    @Schema(description = "告警完成总数")
    private BigDecimal alarmCompared;
    @Schema(description = "故障告警总数")
    private Long faultTotal;
    @Schema(description = "昨天故障告警总数")
    private Long yesterFaultTotal;
    @Schema(description = "昨天故障告警完成总数")
    private BigDecimal faultCompared;

}
