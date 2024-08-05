package com.sn.platform.module.rules.controller.admin.ruleexecute.vo;

import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 规则配置执行记录创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RuleExecuteCreateReqVO extends RuleExecuteBaseVO {

    @SuppressWarnings("all")
    public static RuleExecuteCreateReqVO parse(RuleConfigDO configDO, RuleDO ruleDO) {
        RuleExecuteCreateReqVO instance = new RuleExecuteCreateReqVO();
        instance.setConfigId(configDO.getId());
        instance.setConfigName(configDO.getName());
        instance.setProjectTechnology(configDO.getProjectTechnology());
        instance.setPlanDetailCode(configDO.getPlanDetailCode());
        instance.setRuleId(ruleDO.getId());
        instance.setRuleName(ruleDO.getName());
        instance.setDeviceCode(ruleDO.getDeviceCode());
        instance.setDeviceName(ruleDO.getDeviceName());
        instance.setModelCode(ruleDO.getModelCode());
        instance.setModelName(ruleDO.getModelName());
        instance.setCreateTime(LocalDateTimeUtils.now());
        return instance;
    }
}
