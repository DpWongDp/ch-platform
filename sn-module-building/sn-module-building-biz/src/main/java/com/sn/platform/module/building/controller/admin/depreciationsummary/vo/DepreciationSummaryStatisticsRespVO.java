package com.sn.platform.module.building.controller.admin.depreciationsummary.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Optional;

/**
 * <h1>资产统计</h1>
 *
 * @author laona
 * @since 2025/1/6
 */
@Data
public class DepreciationSummaryStatisticsRespVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 2269984391144055253L;
    /**
     * 总数
     */
    private BigDecimal total;
    /**
     * 本月新增
     */
    private BigDecimal totalThisMonth;
    /**
     * 本年新增
     */
    private BigDecimal totalThisYear;

    public static DepreciationSummaryStatisticsRespVO of() {
        return new DepreciationSummaryStatisticsRespVO();
    }

    public static DepreciationSummaryStatisticsRespVO ofWithDefault() {
        DepreciationSummaryStatisticsRespVO result = DepreciationSummaryStatisticsRespVO.of();
        result.setTotal(BigDecimal.ZERO);
        result.setTotalThisMonth(BigDecimal.ZERO);
        result.setTotalThisYear(BigDecimal.ZERO);
        return result;
    }

    public static DepreciationSummaryStatisticsRespVO of(BigDecimal total, BigDecimal totalThisMonth, BigDecimal totalThisYear) {
        DepreciationSummaryStatisticsRespVO result = DepreciationSummaryStatisticsRespVO.ofWithDefault();
        Optional.ofNullable(total)
                .ifPresent(result::setTotal);
        Optional.ofNullable(totalThisMonth)
                .ifPresent(result::setTotalThisMonth);
        Optional.ofNullable(totalThisYear)
                .ifPresent(result::setTotalThisYear);
        return result;
    }
}
