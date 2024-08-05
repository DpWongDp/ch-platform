package com.sn.platform.module.rules.convert.alarmtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeCreateReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeExcelVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeRespVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.alarmtype.AlarmTypeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 规则告警类型 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface AlarmTypeConvert {

    AlarmTypeConvert INSTANCE = Mappers.getMapper(AlarmTypeConvert.class);

    AlarmTypeDO convert(AlarmTypeCreateReqVO bean);

    AlarmTypeDO convert(AlarmTypeUpdateReqVO bean);

    AlarmTypeRespVO convert(AlarmTypeDO bean);

    List<AlarmTypeRespVO> convertList(List<AlarmTypeDO> list);

    PageResult<AlarmTypeRespVO> convertPage(PageResult<AlarmTypeDO> page);

    List<AlarmTypeExcelVO> convertList02(List<AlarmTypeDO> list);

}
