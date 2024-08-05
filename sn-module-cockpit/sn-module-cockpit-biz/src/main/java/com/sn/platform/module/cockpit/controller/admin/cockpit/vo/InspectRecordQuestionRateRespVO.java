package com.sn.platform.module.cockpit.controller.admin.cockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author laona
 * @since 2023/12/5
 */
@Data
public class InspectRecordQuestionRateRespVO implements Serializable {
    private static final long serialVersionUID = 324327521926000539L;
    /**
     * 问题率(小数 2位)
     */
    @Schema(description = "问题率(小数 2位)")
    private BigDecimal questionRate;
    /**
     * 日环比(2位小数)
     * 环比增长率 =（本期数－上期数）／上期数 ×100%
     */
    @Schema(description = "日环比(2位小数)")
    private BigDecimal ringRate;
    
    public static InspectRecordQuestionRateRespVO defaultInspectRecordQuestionRateRespVO() {
        InspectRecordQuestionRateRespVO respVO = new InspectRecordQuestionRateRespVO();
        respVO.setQuestionRate(BigDecimal.ZERO);
        respVO.setRingRate(BigDecimal.ZERO);
        return respVO;
    }
}
