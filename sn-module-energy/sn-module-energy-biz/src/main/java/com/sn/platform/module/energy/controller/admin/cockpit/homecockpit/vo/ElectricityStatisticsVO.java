package com.sn.platform.module.energy.controller.admin.cockpit.homecockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 用电统计VO
 * @author LLD
 * @date 2024/12/27
 */
@Data
public class ElectricityStatisticsVO {

    @Schema(description = "本日用电/水量")
    private BigDecimal dayTotal;

    @Schema(description = "本月用电/水量")
    private BigDecimal monthTotal;

    @Schema(description = "本年用电/水量")
    private BigDecimal yearTotal;

}
