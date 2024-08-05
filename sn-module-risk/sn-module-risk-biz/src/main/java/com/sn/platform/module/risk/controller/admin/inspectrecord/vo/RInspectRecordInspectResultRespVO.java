package com.sn.platform.module.risk.controller.admin.inspectrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>安全检查记录-检查结果响应结果</h1>
 * @author laona
 * @since 2024/4/1
 */
@NoArgsConstructor(staticName = "of")
@AllArgsConstructor(staticName = "of")
@Data
public class RInspectRecordInspectResultRespVO implements Serializable {
    /**
     * 合格率(返回百分数，两位小数)
     */
    @Schema(description = "合格率(返回百分数，两位小数)")
    private BigDecimal rate;
    
    /**
     * 检查合格
     */
    @Schema(description = "检查合格")
    private BigDecimal qualified;
    
    /**
     * 检查不合格
     */
    @Schema(description = "检查不合格")
    private BigDecimal unqualified;
    
    public static RInspectRecordInspectResultRespVO defaultRInspectRecordInspectResultRespVO() {
        return RInspectRecordInspectResultRespVO.of(BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
    }
}
