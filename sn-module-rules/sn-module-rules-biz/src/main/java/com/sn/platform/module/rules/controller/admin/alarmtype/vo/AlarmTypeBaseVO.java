package com.sn.platform.module.rules.controller.admin.alarmtype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 规则告警类型 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AlarmTypeBaseVO {

    @Schema(description = "规则告警类型", example = "2")
    private String ruleAlarmType;

    @Schema(description = "备注描述")
    private String remarks;
    
    /**
     * 规则告警父级类型
     * 详细参考字典：rules_rule_parent_type
     */
    @Schema(description = "规则告警父级类型 详细参考字典：rules_rule_parent_type")
    private Integer parentType;
}
