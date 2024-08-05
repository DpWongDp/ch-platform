package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>用电总量</h1>
 * @author laona
 * @since 2024-05-27
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class LocationDeviceReportDimensionRespVO implements Serializable {
    /**
     * 总量
     */
    @Schema(description = "总量")
    private BigDecimal total;
    /**
     * 同比(百分数值)
     */
    @Schema(description = "同比(百分数值)")
    private BigDecimal YoY;
    /**
     * 上一个的总量
     */
    @Schema(description = "上一个的总量")
    private BigDecimal previousTotal;
    /**
     * 环比(百分数值)
     */
    @Schema(description = "环比(百分数值)")
    private BigDecimal QoQ;
    /**
     * 上一个时期的总量
     */
    @Schema(description = "上一个时期的总量")
    private BigDecimal lastTotal;
    
    public static LocationDeviceReportDimensionRespVO of() {
        return new LocationDeviceReportDimensionRespVO();
    }
    
    public static LocationDeviceReportDimensionRespVO ofWithDefaultValue() {
        return LocationDeviceReportDimensionRespVO.of(
                BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
    }
}
