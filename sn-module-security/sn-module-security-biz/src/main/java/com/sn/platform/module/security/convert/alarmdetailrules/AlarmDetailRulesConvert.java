package com.sn.platform.module.security.convert.alarmdetailrules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesCreateReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesExcelVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesRespVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmdetailrules.AlarmDetailRulesDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 告警类型接收规则 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface AlarmDetailRulesConvert {

    AlarmDetailRulesConvert INSTANCE = Mappers.getMapper(AlarmDetailRulesConvert.class);

    AlarmDetailRulesDO convert(AlarmDetailRulesCreateReqVO bean);

    AlarmDetailRulesDO convert(AlarmDetailRulesUpdateReqVO bean);

    AlarmDetailRulesRespVO convert(AlarmDetailRulesDO bean);

    List<AlarmDetailRulesRespVO> convertList(List<AlarmDetailRulesDO> list);

    PageResult<AlarmDetailRulesRespVO> convertPage(PageResult<AlarmDetailRulesDO> page);

    List<AlarmDetailRulesExcelVO> convertList02(List<AlarmDetailRulesDO> list);

}
