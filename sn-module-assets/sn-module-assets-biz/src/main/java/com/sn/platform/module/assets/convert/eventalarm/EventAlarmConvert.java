package com.sn.platform.module.assets.convert.eventalarm;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmCreateReqVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmExcelVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.eventalarm.EventAlarmDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备管理告警 Convert
 *
 * @author tester11
 */
@Mapper
public interface EventAlarmConvert {

    EventAlarmConvert INSTANCE = Mappers.getMapper(EventAlarmConvert.class);

    EventAlarmDO convert(EventAlarmCreateReqVO bean);

    EventAlarmDO convert(EventAlarmUpdateReqVO bean);

    EventAlarmRespVO convert(EventAlarmDO bean);

    List<EventAlarmRespVO> convertList(List<EventAlarmDO> list);

    PageResult<EventAlarmRespVO> convertPage(PageResult<EventAlarmDO> page);

    List<EventAlarmExcelVO> convertList02(List<EventAlarmDO> list);

}
