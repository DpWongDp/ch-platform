package com.sn.platform.module.rule.controller.admin.ruleinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * <h1>规则物模型 VO</h1>
 * @author laona
 * @since 2024-10-08
 */
@Schema(description = "管理后台 - 规则物模型 VO")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RuleTriggerVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -5290573403535033224L;
    /**
     * 物模型编码
     */
    @Schema(description = "物模型编码")
    private String code;
    /**
     * 物模型名称
     */
    @Schema(description = "物模型名称")
    private String name;
    /**
     * 物模型单位
     */
    @Schema(description = "物模型单位")
    private String unit;
    /**
     * 条件
     */
    @Schema(description = "条件")
    private String condition;
    /**
     * 符号，与 condition 对应
     */
    @Schema(description = "符号，与 condition 对应")
    private String symbol;
    /**
     * 数值类型，bool or number
     */
    @Schema(description = "数值类型，bool or number")
    private String type;
    /**
     * 阈值
     */
    @Schema(description = "阈值")
    private String threshold;
    /**
     * 实时的数值(上报的数据值)，用于规则判断
     */
    private String value;
}
