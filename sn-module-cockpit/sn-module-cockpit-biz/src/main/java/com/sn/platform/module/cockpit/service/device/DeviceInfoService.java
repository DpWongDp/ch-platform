package com.sn.platform.module.cockpit.service.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.dto.BimDeviceMetaDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.deviceInfo.BimDeviceInfoVO;

import java.util.List;

public interface DeviceInfoService {

    /**
     * 根据设备编号获取设备详情信息。
     *
     * @param deviceCode 设备编号
     * @return 设备详情信息
     */
    CommonResult<BimDeviceInfoVO> getDeviceInfoByDeviceCode(String deviceCode);

    /**
     * 根据设备编号获取设备实时信息。
     *
     * @param deviceCode 设备编号
     * @return 设备实时信息
     */
    CommonResult<List<BimDeviceMetaDTO>> getRealTimeInfoByDeviceCode(String deviceCode);
}
