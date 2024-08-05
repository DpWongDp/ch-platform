package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 能源态势 - 电水气本月统计 VO
 * @author LLD
 * @date 2024/5/27
 */
@Data
public class EnergyMonthElectWaterGasVO {

    @Schema(description = "本月用电量")
    private BigDecimal elect;

    @Schema(description = "本月用电量环比")
    private BigDecimal electQoq;

    @Schema(description = "本月用电量同比")
    private BigDecimal electYoy;

    @Schema(description = "本月用电量环比值")
    private BigDecimal electMonthQoq;

    @Schema(description = "本月用电量同比值")
    private BigDecimal electYearYoy;

    @Schema(description = "本月用水量")
    private BigDecimal water;

    @Schema(description = "本月用水环比值")
    private BigDecimal waterMonthQoq;

    @Schema(description = "本月用水同比值")
    private BigDecimal waterYearYoy;

    @Schema(description = "本月用水环比")
    private BigDecimal waterQoq;

    @Schema(description = "本月用水同比")
    private BigDecimal waterYoy;

    @Schema(description = "本月用气量")
    private BigDecimal gas;

    @Schema(description = "本月用气量环比值")
    private BigDecimal gasMonthQoq;

    @Schema(description = "本月用气量同比值")
    private BigDecimal gasYearYoy;

    @Schema(description = "本月用气量环比")
    private BigDecimal gasQoq;

    @Schema(description = "本月用气量同比")
    private BigDecimal gasYoy;

    public static EnergyMonthElectWaterGasVO of(){
        EnergyMonthElectWaterGasVO vo = new EnergyMonthElectWaterGasVO();
        vo.setElect(BigDecimal.ZERO);
        vo.setElectMonthQoq(BigDecimal.ZERO);
        vo.setElectYearYoy(BigDecimal.ZERO);
        vo.setElectQoq(BigDecimal.ZERO);
        vo.setElectYoy(BigDecimal.ZERO);

        vo.setWater(BigDecimal.ZERO);
        vo.setWaterMonthQoq(BigDecimal.ZERO);
        vo.setWaterYearYoy(BigDecimal.ZERO);
        vo.setWaterQoq(BigDecimal.ZERO);
        vo.setWaterYoy(BigDecimal.ZERO);

        vo.setGas(BigDecimal.ZERO);
        vo.setGasMonthQoq(BigDecimal.ZERO);
        vo.setGasYearYoy(BigDecimal.ZERO);
        vo.setGasQoq(BigDecimal.ZERO);
        vo.setGasYoy(BigDecimal.ZERO);
        return vo;
    }
}
