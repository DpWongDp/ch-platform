package com.sn.platform.module.cockpit.service.device.impl;

import cn.hutool.core.bean.BeanUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.BimDeviceMetaDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.deviceInfo.BimDeviceInfoVO;
import com.sn.platform.module.cockpit.service.device.DeviceInfoService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
}
