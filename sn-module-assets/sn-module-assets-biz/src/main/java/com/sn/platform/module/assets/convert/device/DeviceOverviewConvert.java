package com.sn.platform.module.assets.convert.device;

import com.sn.platform.module.assets.api.device.dto.DeviceProductCountRespDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceProductCountRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author LLD
 * @date 2024/1/12
 */
@Mapper
public interface DeviceOverviewConvert {

    DeviceOverviewConvert INSTANCE = Mappers.getMapper(DeviceOverviewConvert.class);

    List<DeviceProductCountRespDTO> convertList(List<DeviceProductCountRespVO> vos);
}
