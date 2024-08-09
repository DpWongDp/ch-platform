package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 能耗分析 VO
 * @author LLD
 * @date 2024/5/28
 */
@Data
public class EnergyExpendAnalyzeVO {

    @Schema(description = "本年节约能耗/产值")
    private BigDecimal economizeEnergy;

    @Schema(description = "计划用能/计划产值")
    private BigDecimal projectEnergy;

    @Schema(description = "实际用能")
    private BigDecimal actualEnergy;

    public static EnergyExpendAnalyzeVO of(){
        EnergyExpendAnalyzeVO vo = new EnergyExpendAnalyzeVO();
        vo.setEconomizeEnergy(BigDecimal.ZERO);
        vo.setProjectEnergy(BigDecimal.ZERO);
        vo.setActualEnergy(BigDecimal.ZERO);
        return vo;
    }
}
