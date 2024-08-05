package com.sn.platform.module.risk.api.inspectrecord.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author laona
 * @since 2023/12/5
 */
@Data
public class InspectRecordQuestionRateRespDTO implements Serializable {
    private static final long serialVersionUID = 324327521926000539L;
    /**
     * 问题率(小数 2位)
     */
    @Schema(description = "问题率(小数 2位), 平均隐患率=不合格检查数/检查项目总数")
    private BigDecimal questionRate;
    /**
     * 日环比(2位小数)
     * 环比增长率 =（本期数－上期数）／上期数 ×100%
     */
    @Schema(description = "日环比(2位小数)")
    private BigDecimal ringRate;
    
    public static InspectRecordQuestionRateRespDTO defaultInspectRecordQuestionRateRespDTO() {
        InspectRecordQuestionRateRespDTO respDTO = new InspectRecordQuestionRateRespDTO();
        respDTO.setQuestionRate(BigDecimal.ZERO);
        respDTO.setRingRate(BigDecimal.ZERO);
        return respDTO;
    }
}
