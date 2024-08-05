package com.sn.platform.module.rules.convert.ruleexecute;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteCreateReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteExcelVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteRespVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 规则配置执行记录 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface RuleExecuteConvert {

    RuleExecuteConvert INSTANCE = Mappers.getMapper(RuleExecuteConvert.class);

    RuleExecuteDO convert(RuleExecuteCreateReqVO bean);

    RuleExecuteDO convert(RuleExecuteUpdateReqVO bean);

    RuleExecuteRespVO convert(RuleExecuteDO bean);

    List<RuleExecuteRespVO> convertList(List<RuleExecuteDO> list);

    PageResult<RuleExecuteRespVO> convertPage(PageResult<RuleExecuteDO> page);

    List<RuleExecuteExcelVO> convertList02(List<RuleExecuteDO> list);

}
