package com.sn.platform.module.assets.convert.deviceruntime;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimeExcelVO;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimeRespVO;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.deviceruntime.DeviceRunTimeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备运行时长记录 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface DeviceRunTimeConvert {

    DeviceRunTimeConvert INSTANCE = Mappers.getMapper(DeviceRunTimeConvert.class);

    DeviceRunTimeDO convert(DeviceRunTimeCreateReqVO bean);

    DeviceRunTimeDO convert(DeviceRunTimeUpdateReqVO bean);

    DeviceRunTimeRespVO convert(DeviceRunTimeDO bean);

    List<DeviceRunTimeRespVO> convertList(List<DeviceRunTimeDO> list);

    PageResult<DeviceRunTimeRespVO> convertPage(PageResult<DeviceRunTimeDO> page);

    List<DeviceRunTimeExcelVO> convertList02(List<DeviceRunTimeDO> list);

}
