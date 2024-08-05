package com.sn.platform.module.security.convert.alarm;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmCountRespDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmRespDTO;
import com.sn.platform.module.security.controller.admin.alarm.vo.*;
import com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全管理告警 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface AlarmEventConvert {

    AlarmEventConvert INSTANCE = Mappers.getMapper(AlarmEventConvert.class);

    AlarmEventDO convert(AlarmEventCreateReqVO bean);

    AlarmEventDO convert(AlarmEventUpdateReqVO bean);

    AlarmEventRespVO convert(AlarmEventDO bean);

    List<AlarmEventRespVO> convertList(List<AlarmEventDO> list);

    PageResult<AlarmEventRespVO> convertPage(PageResult<AlarmEventDO> page);

    List<AlarmEventExcelVO> convertList02(List<AlarmEventDO> list);

    List<AlarmEventExcelVO> convertList03(List<AlarmEventDO> list);

    List<SecurityAlarmCountRespDTO> convertListCountDto(List<AlarmCountRespVO> alarmCountRespVOS);

    AlarmEventDO convertData(AlarmEventUpdateDataReqVO bean);

    SecurityAlarmRespDTO convertListCountDto(AlarmEventDO alarmEvent);

    List<AlarmDtEventExcelVO> convertList04(List<AlarmEventDO> list);

    List<SecurityAlarmRespDTO> convertListDto(List<AlarmEventDO> alarmEventList);
}
