package com.sn.platform.module.cockpit.service.device.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.*;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.deviceInfo.BimDeviceInfoVO;
import com.sn.platform.module.cockpit.service.device.DeviceInfoService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
@Slf4j
public class DeviceInfoServiceImpl implements DeviceInfoService {

    private final DeviceApi deviceApi;

    @Override
    public CommonResult<BimDeviceInfoVO> getDeviceInfoByDeviceCode(String deviceCode) {
        DeviceQueryRespDTO dto = new DeviceQueryRespDTO();
        dto.setDeviceCode(deviceCode);
        DeviceRespDTO respDTO = deviceApi.getByDeviceCode(dto).getCheckedData();
        BimDeviceInfoVO deviceInfoVO = new BimDeviceInfoVO();
        BeanUtil.copyProperties(respDTO, deviceInfoVO);
        return CommonResult.success(deviceInfoVO);
    }

    @Override
    public CommonResult<List<BimDeviceMetaDTO>> getRealTimeInfoByDeviceCode(String deviceCode) {
        return deviceApi.getRealTimeMetaData(deviceCode);
    }

    @Override
    public CommonResult<DeviceControlRespMessageDTO> invoke(DeviceControlReqMessageDTO deviceControlReqMessageDTO) {
        DeviceQueryRespDTO deviceQueryRespDTO = DeviceQueryRespDTO.of()
                .setDeviceCode(deviceControlReqMessageDTO.getThingId());
        DeviceRespDTO deviceRespDTO = deviceApi.getByDeviceCode(deviceQueryRespDTO).getCheckedData();
        if (ObjectUtil.isNull(deviceRespDTO) || StringUtils.isBlank(deviceRespDTO.getThirdId())) {
            log.info("该设备编号没有对应设备，或者没有对应三方标识，本次反控结束");
            return CommonResult.error(GlobalErrorCodeConstants.INTERNAL_SERVICE_ERROR.getCode(),
                    "该设备编号没有对应设备，或者没有对应三方标识，本次反控结束");
        }
        String thirdId = deviceRespDTO.getThirdId();
        deviceControlReqMessageDTO.setThingId(thirdId);
        DeviceControlRespMessageDTO respMessageDTO = deviceApi.deviceControlSync(thirdId, deviceControlReqMessageDTO)
                .getCheckedData();
        return CommonResult.success(respMessageDTO);
    }

    @Override
    public CommonResult<BimDeviceInfoVO> getDeviceInfoByThirdId(String thirdId) {
        DeviceQueryRespDTO dto = new DeviceQueryRespDTO();
        dto.setThirdId(thirdId);
        DeviceRespDTO respDTO = deviceApi.getByDeviceCode(dto).getCheckedData();
        BimDeviceInfoVO deviceInfoVO = new BimDeviceInfoVO();
        BeanUtil.copyProperties(respDTO, deviceInfoVO);
        return CommonResult.success(deviceInfoVO);
    }
}
