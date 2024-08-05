package com.sn.platform.module.assets.convert.device;

import com.sn.platform.module.assets.api.device.dto.EventAlarmPointRunCountRespDTO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmPointRunCountRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author LLD
 * @date 2024/1/12
 */
@Mapper
public interface DeviceLowCarbonConvert {

    DeviceLowCarbonConvert INSTANCE = Mappers.getMapper(DeviceLowCarbonConvert.class);

    EventAlarmPointRunCountRespDTO convert(EventAlarmPointRunCountRespVO vo);
}
