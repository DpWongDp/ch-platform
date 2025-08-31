package com.sn.platform.module.cockpit.service.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.dto.BimDeviceMetaDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceControlReqMessageDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceControlRespMessageDTO;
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
     * 根据第三方标识获取设备详情信息。
     *
     * @param thirdId 设备编号
     * @return 设备详情信息
     */
    CommonResult<BimDeviceInfoVO> getDeviceInfoByThirdId(String thirdId);


    /**
     * 根据设备编号获取设备实时信息。
     *
     * @param deviceCode 设备编号
     * @return 设备实时信息
     */
    CommonResult<List<BimDeviceMetaDTO>> getRealTimeInfoByDeviceCode(String deviceCode);

    /**
     * 反控设备。
     *
     * @param deviceControlReqMessageDTO 反控对象类
     * @return 反控结果
     */
    CommonResult<DeviceControlRespMessageDTO> invoke(DeviceControlReqMessageDTO deviceControlReqMessageDTO);
}
