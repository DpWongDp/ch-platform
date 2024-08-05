package com.sn.platform.module.rules.controller.admin.devicerulebind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 设备规则绑定关系 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DeviceRuleBindBaseVO {

    @Schema(description = "设备规则ID", example = "17357")
    private Long deviceRuleId;

    @Schema(description = "设备规则名称", example = "赵六")
    private String deviceRuleName;

    @Schema(description = "规则ID", example = "19582")
    private String ruleId;

    @Schema(description = "规则名称", example = "王五")
    private String ruleName;

}
