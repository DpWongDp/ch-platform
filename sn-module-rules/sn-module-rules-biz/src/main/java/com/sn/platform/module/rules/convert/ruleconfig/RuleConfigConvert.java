package com.sn.platform.module.rules.convert.ruleconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigCreateReqVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigExcelVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigRespVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 告警规则配置 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface RuleConfigConvert {

    RuleConfigConvert INSTANCE = Mappers.getMapper(RuleConfigConvert.class);

    RuleConfigDO convert(RuleConfigCreateReqVO bean);

    RuleConfigDO convert(RuleConfigUpdateReqVO bean);

    RuleConfigRespVO convert(RuleConfigDO bean);

    List<RuleConfigRespVO> convertList(List<RuleConfigDO> list);

    PageResult<RuleConfigRespVO> convertPage(PageResult<RuleConfigDO> page);

    List<RuleConfigExcelVO> convertList02(List<RuleConfigDO> list);

}
