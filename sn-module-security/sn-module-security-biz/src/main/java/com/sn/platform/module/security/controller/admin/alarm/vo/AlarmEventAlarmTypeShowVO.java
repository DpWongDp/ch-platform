package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "安全管理 - 安全管理告警 Response VO")
@Data
@ToString(callSuper = true)
public class AlarmEventAlarmTypeShowVO {

    @Schema(description = "total")
    private BigDecimal total;

    @Schema(description = "占比")
    private BigDecimal rate;

    @Schema(description = "名称")
    private String alarmType;

}
