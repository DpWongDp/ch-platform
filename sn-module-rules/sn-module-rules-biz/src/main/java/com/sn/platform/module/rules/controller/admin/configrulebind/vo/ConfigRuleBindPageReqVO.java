package com.sn.platform.module.rules.controller.admin.configrulebind.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 规则配置和规则参数关系分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ConfigRuleBindPageReqVO extends PageParam {

    @Schema(description = "告警规则配置 ID", example = "9804")
    private String configId;

    @Schema(description = "告警规则配置名称", example = "赵六")
    private String configName;

    @Schema(description = "规则参数 ID", example = "19197")
    private String ruleId;

    @Schema(description = "规则参数名称", example = "李四")
    private String ruleName;

}
