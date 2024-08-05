package com.sn.platform.module.rules.convert.devicerule;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRuleCreateReqVO;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRuleExcelVO;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRuleRespVO;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRuleUpdateReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindCreateReqVO;
import com.sn.platform.module.rules.dal.dataobject.devicerule.DeviceRuleDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备规则 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface DeviceRuleConvert {

    DeviceRuleConvert INSTANCE = Mappers.getMapper(DeviceRuleConvert.class);

    DeviceRuleDO convert(DeviceRuleCreateReqVO bean);

    DeviceRuleDO convert(DeviceRuleUpdateReqVO bean);

    DeviceRuleRespVO convert(DeviceRuleDO bean);

    List<DeviceRuleRespVO> convertList(List<DeviceRuleDO> list);

    PageResult<DeviceRuleRespVO> convertPage(PageResult<DeviceRuleDO> page);

    List<DeviceRuleExcelVO> convertList02(List<DeviceRuleDO> list);

    @Mappings(value = {
            @Mapping(source = "deviceRuleDO.id", target = "deviceRuleId"),
            @Mapping(source = "deviceRuleDO.name", target = "deviceRuleName"),
            @Mapping(source = "ruleDO.id", target = "ruleId"),
            @Mapping(source = "ruleDO.name", target = "ruleName")
    })
    DeviceRuleBindCreateReqVO convert(DeviceRuleDO deviceRuleDO, RuleDO ruleDO);
}
