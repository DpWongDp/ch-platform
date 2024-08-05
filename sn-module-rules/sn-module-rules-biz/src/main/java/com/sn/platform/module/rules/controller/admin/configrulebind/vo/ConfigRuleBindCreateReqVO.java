package com.sn.platform.module.rules.controller.admin.configrulebind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 规则配置和规则参数关系创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ConfigRuleBindCreateReqVO extends ConfigRuleBindBaseVO {

}
