package com.sn.platform.module.energy.controller.admin.warningthreshold.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 预警阈值 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class WarningThresholdBaseVO {

    @Schema(description = "预警配置id", example = "26326")
    private Long warningConfigId;

    @Schema(description = "阈值key")
    private String thresholdKey;

    @Schema(description = "阈值key对应的值")
    private BigDecimal thresholdValue;


}
