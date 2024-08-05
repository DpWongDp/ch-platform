package com.sn.platform.module.security.convert.alarmrules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOCreateReqVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOExcelVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDORespVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmrules.AlarmRulesDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 告警规则 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface AlarmRulesDOConvert {

    AlarmRulesDOConvert INSTANCE = Mappers.getMapper(AlarmRulesDOConvert.class);

    AlarmRulesDO convert(AlarmRulesDOCreateReqVO bean);

    AlarmRulesDO convert(AlarmRulesDOUpdateReqVO bean);

    AlarmRulesDORespVO convert(AlarmRulesDO bean);

    List<AlarmRulesDORespVO> convertList(List<AlarmRulesDO> list);

    PageResult<AlarmRulesDORespVO> convertPage(PageResult<AlarmRulesDO> page);

    List<AlarmRulesDOExcelVO> convertList02(List<AlarmRulesDO> list);

}
