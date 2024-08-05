package com.sn.platform.module.risk.controller.admin.inspectrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>安全检查记录趋势响应 VO</h1>
 * @author laona
 * @since 2024/4/1
 */
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
@Data
public class RInspectRecordTrendRespVO implements Serializable {
    
    /**
     * 维度
     */
    @Schema(description = "维度")
    private String dimension;
    
    /**
     * 值
     */
    @Schema(description = "值")
    private BigDecimal value;
    
    public static RInspectRecordTrendRespVO defaultRInspectRecordTrendRespVO(String dimension) {
        return RInspectRecordTrendRespVO.of(dimension, BigDecimal.ZERO);
    }
}
