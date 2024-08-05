package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>区域用能 Banner VO</h1>
 * @author laona
 * @since 2024-05-20
 */
@Data
@Schema(description = "管理后台 - 区域用能 Banner Resp VO")
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class LocationDeviceBannerRespVO implements Serializable {
    
    @Schema(description = "昨天用量")
    private BigDecimal yesterdayTotal;
    @Schema(description = "今天用量")
    private BigDecimal todayTotal;
    /**
     * 日环比(百分数)
     */
    @Schema(description = "日环比(百分数)")
    private BigDecimal dayQOQ;
    @Schema(description = "上月用量")
    private BigDecimal lastMonthTotal;
    @Schema(description = "当月用量")
    private BigDecimal currentMonthTotal;
    /**
     * 月环比(百分数)
     */
    @Schema(description = "月环比(百分数)")
    private BigDecimal monthQOQ;
    
    public static LocationDeviceBannerRespVO of() {
        return LocationDeviceBannerRespVO.of(
                BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO
        );
    }
}
