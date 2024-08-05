package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "安全管理 - 安全管理告警 Response VO")
@Data
@ToString(callSuper = true)
public class AlarmEventTodayShowVO {

    @Schema(description = "toDealNum")
    private BigDecimal toDealNum;

    @Schema(description = "dealNum")
    private BigDecimal dealNum;

    @Schema(description = "名称")
    private BigDecimal todayNum;

}
