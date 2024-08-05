package com.sn.platform.module.security.controller.admin.alarmdetailrules.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 告警类型接收规则 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AlarmDetailRulesBaseVO {

    @Schema(description = "规则编码")
    private String ruleCode;

    @Schema(description = "告警类型", example = "1")
    private Integer alarmType;

    @Schema(description = "处理状态 0停用 1启用", example = "1")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "阈值（各种告警类型产生阈值）上限")
    private BigDecimal thresholdUp;

    @Schema(description = "阈值（各种告警类型产生阈值）下限")
    private BigDecimal thresholdDown;

    @Schema(description = "是否接收（0否 1是）")
    private Integer isReceive;

    @Schema(description = "接收频率")
    private Integer frequency;
}
