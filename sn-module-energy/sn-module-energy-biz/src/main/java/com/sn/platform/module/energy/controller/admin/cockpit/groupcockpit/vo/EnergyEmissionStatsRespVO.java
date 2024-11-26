package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "集团侧-能效驾驶舱-碳排统计基准值柱状图返回值对象")
public class EnergyEmissionStatsRespVO {

    @Schema(description = "园区名称")
    private String parkName;

    @Schema(description = "人均能源(电/水/碳)排放")
    private BigDecimal perCapitaEnergyEmission;

    @Schema(description = "单位面积能源(电/水/碳)排放")
    private BigDecimal unitAreaEnergyEmission;
}