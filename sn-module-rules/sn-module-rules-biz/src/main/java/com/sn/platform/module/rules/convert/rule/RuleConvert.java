package com.sn.platform.module.rules.convert.rule;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleCreateReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleExcelVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleRespVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 规则设置 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface RuleConvert {

    RuleConvert INSTANCE = Mappers.getMapper(RuleConvert.class);

    RuleDO convert(RuleCreateReqVO bean);

    RuleDO convert(RuleUpdateReqVO bean);

    RuleRespVO convert(RuleDO bean);

    List<RuleRespVO> convertList(List<RuleDO> list);

    PageResult<RuleRespVO> convertPage(PageResult<RuleDO> page);

    List<RuleExcelVO> convertList02(List<RuleDO> list);

}
