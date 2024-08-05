package com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Schema(description = "评价VO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RepairEvaluationCountRespVO implements Serializable {
    private static final long serialVersionUID = -3918338637233545607L;
    /**
     * 维度
     */
    @Schema(description = "维度")
    private String dimension;
    /**
     * 数值
     */
    @Schema(description = "数值")
    private BigDecimal value;
}
