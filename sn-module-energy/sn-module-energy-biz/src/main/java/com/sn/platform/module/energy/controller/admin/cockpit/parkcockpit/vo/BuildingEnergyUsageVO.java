package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "能耗分析-楼宇用能占比返回值对象")
public class BuildingEnergyUsageVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "楼宇名称")
    private String buildingName;

    @Schema(description = "用能量")
    private BigDecimal usage;

    @Schema(description = "占比")
    private BigDecimal proportion;

    @Schema(description = "单位")
    private String unit;
}