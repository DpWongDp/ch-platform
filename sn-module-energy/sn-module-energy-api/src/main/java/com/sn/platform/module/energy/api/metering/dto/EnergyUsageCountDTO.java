package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LLD
 * @date 2025/1/7
 */
@Data
public class EnergyUsageCountDTO {

    @Schema(description = "区域维度")
    private List<String> xAxisList;

    @Schema(description = "数据维度")
    private List<BigDecimal> data;
}
