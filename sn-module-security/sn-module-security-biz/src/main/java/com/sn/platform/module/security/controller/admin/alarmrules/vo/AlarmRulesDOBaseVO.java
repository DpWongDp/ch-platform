package com.sn.platform.module.security.controller.admin.alarmrules.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 告警规则 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AlarmRulesDOBaseVO {

    @Schema(description = "规则编码")
    @NotNull(message = "规则编码不能为空")
    private String ruleCode;

    @Schema(description = "规则名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotNull(message = "规则名称不能为空")
    private String ruleName;

    @Schema(description = "宏观告警类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "宏观告警类型不能为空")
    private Integer orderType;

    @Schema(description = "处理状态 0停用 1启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "处理状态 0停用 1启用不能为空")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "告警级别", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "告警级别不能为空")
    private Integer alarmLevel;

    @Schema(description = "处理方式（0人工处理 1仅做记录）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "处理方式（0人工处理 1仅做记录）不能为空")
    private Integer dealType;

    @Schema(description = "是否推送app（0否 1是）", example = "1")
    private Integer isPush;


}
