package com.sn.platform.module.rules.convert.configrulebind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindCreateReqVO;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindExcelVO;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindRespVO;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 规则配置和规则参数关系 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface ConfigRuleBindConvert {

    ConfigRuleBindConvert INSTANCE = Mappers.getMapper(ConfigRuleBindConvert.class);

    ConfigRuleBindDO convert(ConfigRuleBindCreateReqVO bean);

    ConfigRuleBindDO convert(ConfigRuleBindUpdateReqVO bean);

    ConfigRuleBindRespVO convert(ConfigRuleBindDO bean);

    List<ConfigRuleBindRespVO> convertList(List<ConfigRuleBindDO> list);

    PageResult<ConfigRuleBindRespVO> convertPage(PageResult<ConfigRuleBindDO> page);

    List<ConfigRuleBindExcelVO> convertList02(List<ConfigRuleBindDO> list);
    
    default ConfigRuleBindCreateReqVO convert(RuleConfigDO ruleConfigDO, RuleDO ruleDO) {
        ConfigRuleBindCreateReqVO createReqVO = new ConfigRuleBindCreateReqVO();
        createReqVO.setConfigId(ruleConfigDO.getId());
        createReqVO.setConfigName(ruleConfigDO.getName());
        createReqVO.setRuleId(ruleDO.getId());
        createReqVO.setRuleName(ruleDO.getName());
        return createReqVO;
    }
}
