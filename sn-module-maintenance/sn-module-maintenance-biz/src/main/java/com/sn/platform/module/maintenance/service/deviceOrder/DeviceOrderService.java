package com.sn.platform.module.maintenance.service.deviceOrder;

import com.sn.platform.module.maintenance.controller.admin.deviceorder.vo.DeviceOrderCountRespVO;

/**
 * 生产设备工单 Service 接口
 *
 * @author 广西文船
 */
public interface DeviceOrderService {

    DeviceOrderCountRespVO findDevicOrderCount(String deviceId);
}
