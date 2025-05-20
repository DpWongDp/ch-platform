package com.sn.platform.module.assets.convert.device;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.dto.DeviceProductCategoryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceStatisticsRespDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.*;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmChildTypeRespVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceDeviceRespVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.security.api.security.dto.EventAlarmChildTypeRespDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备信息 Convert
 *
 * @author lidongming
 */
@Mapper
public interface DeviceBatchConvert {

    DeviceBatchConvert INSTANCE = Mappers.getMapper(DeviceBatchConvert.class);

    DeviceRespVO convert(DeviceBatchPageVO bean);

    DeviceBatchPageReqVO convert(DevicePageReqVO bean);

    List<DeviceRespVO> convertList(List<DeviceBatchPageVO> list);

    PageResult<DeviceRespVO> convertPage(PageResult<DeviceBatchPageVO> page);

    List<DeviceExcelVO> convertList02(List<DeviceBatchPageVO> list);
}
