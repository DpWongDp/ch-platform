package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 首页(驾驶舱)-近12月能耗统计响应对象
 * @date 2024/12/26
 */
@Data
@Builder
public class HomeEnergyStatisticsRespDTO {

    @Schema(description = "标签")
    private String label;

    @Schema(description = "能耗总量")
    private BigDecimal value;

    @Schema(description = "上期能耗总量")
    private BigDecimal lastValue;

}
