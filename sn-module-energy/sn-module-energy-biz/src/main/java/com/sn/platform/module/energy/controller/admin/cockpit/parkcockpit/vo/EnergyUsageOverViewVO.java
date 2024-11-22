package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-能效驾驶舱-用水用电概况返回值对象")
public class EnergyUsageOverViewVO {

    @Schema(description = "名称")
    private String name;

    @Schema(description = "用能量")
    private BigDecimal usage;

    @Schema(description = "占比")
    private BigDecimal proportion;
}