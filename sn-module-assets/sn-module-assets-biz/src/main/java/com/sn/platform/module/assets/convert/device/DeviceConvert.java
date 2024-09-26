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
public interface DeviceConvert {

    DeviceConvert INSTANCE = Mappers.getMapper(DeviceConvert.class);

    DeviceDO convert(DeviceCreateReqVO bean);

    DeviceDO convert(DeviceUpdateReqVO bean);

    DeviceRespVO convert(DeviceDO bean);

    DeviceBatchPageReqVO convert(DevicePageReqVO bean);

    List<DeviceRespVO> convertList(List<DeviceDO> list);

    PageResult<DeviceRespVO> convertPage(PageResult<DeviceDO> page);

    List<DeviceExcelVO> convertList02(List<DeviceDO> list);
    @Mappings(value = {
            @Mapping(source = "spaceName", target = "devicePlace"),
            @Mapping(source = "spaceId", target = "devicePlaceId")
    })

    DeviceRespDTO convertDto(DeviceDO bean);

    List<DeviceRespDTO> convertDtoList(List<DeviceDO> spaceDeviceTemp);

    List<SpaceDeviceRespVO> convertVoList(List<DeviceDO> deviceDOList);
    @Mappings(value = {
            @Mapping(source = "deviceName", target = "label")
    })

    SpaceDeviceRespVO convertVo(DeviceDO bean);

    List<DeviceProductCategoryRespDTO> convertCountDtoList(List<DeviceProductCategoryRespVO> deviceProductCategoryRespVOS);

    PageResult<SpaceRespDTO> convertSpaceDTO(PageResult<SpaceDO> page);

    List<DeviceRespDTO> convertDeviceDTO(List<DeviceDO> iPage);

    List<DeviceCarbonRespVO> convertCarbonList(List<DeviceDO> deviceDOList);

    PageResult<DeviceCarbonRespVO> convertCarbonPage(PageResult<DeviceDO> deviceDOPageResult);

    DeviceRespDTO convertSpaceDeviceDTO(SpaceDO space);

    List<EventAlarmChildTypeRespVO> convertChildTypeRespDTO(List<EventAlarmChildTypeRespDTO> list);

    DeviceStatisticsRespDTO convertDeviceStatisticsDTO(DeviceStatisticsRespVO deviceStatisticsRespVO);

    PageResult<DeviceRespDTO> convertDevicePageDTO(PageResult<DeviceRespVO> deviceList);
}
