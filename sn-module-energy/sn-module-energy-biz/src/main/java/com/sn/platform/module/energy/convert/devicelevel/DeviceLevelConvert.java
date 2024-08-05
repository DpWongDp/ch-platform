package com.sn.platform.module.energy.convert.devicelevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.*;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 仪表层级配置管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface DeviceLevelConvert {

    DeviceLevelConvert INSTANCE = Mappers.getMapper(DeviceLevelConvert.class);

    DeviceLevelDO convert(DeviceLevelCreateReqVO bean);

    DeviceLevelDO convert(DeviceLevelUpdateReqVO bean);

    DeviceLevelRespVO convert(DeviceLevelDO bean);

    List<DeviceLevelRespVO> convertList(List<DeviceLevelDO> list);

    PageResult<DeviceLevelRespVO> convertPage(PageResult<DeviceLevelDO> page);

    List<DeviceLevelExcelVO> convertList02(List<DeviceLevelDO> list);

    List<DeviceLevelExcelVO> convertList03(List<DeviceLevelRespVO> list);

    List<MeterDeviceExcelVO> convertList04(List<DeviceLevelRespVO> list);

    List<MeterDeviceHistoryExcelVO> convertList05(List<DeviceLevelRespVO> list);

    List<MeterWaterHistoryExcelVO> convertList06(List<DeviceLevelRespVO> list);

    List<MeterDeviceWaterExcelVO> convertWaterList(List<DeviceLevelRespVO> list);
}
