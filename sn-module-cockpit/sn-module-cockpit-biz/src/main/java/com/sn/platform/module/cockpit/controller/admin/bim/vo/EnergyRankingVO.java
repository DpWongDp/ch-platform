package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 能源排名
 * @author LLD
 * @date 2024/12/5
 */
@Data
public class EnergyRankingVO {

    @Schema(description = "区域名称")
    private String name;

    @Schema(description = "区域总用水/电量")
    private BigDecimal total;

    @Schema(description = "当年区域总用水/电量")
    private BigDecimal currentYear;

    @Schema(description = "上年区域总用水/电量")
    private BigDecimal lastYear;

    @Schema(description = "当月区域总用水/电量")
    private BigDecimal currentMonth;

    @Schema(description = "上月区域总用水/电量")
    private BigDecimal lastMonth;

    @Schema(description = "当日区域总用水/电量")
    private BigDecimal today;
}
