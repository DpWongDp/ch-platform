package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author gxwc
 */
@Schema(description = "管理后台 - 电表,水表,气表用能统计 Request VO")
@Data
@Builder
@ToString(callSuper = true)
public class MeteringCountRespVO{

    @Schema(description = "统计x")
    private String name;

    @Schema(description = "统计y")
    private BigDecimal value;
}
