package com.sn.platform.module.assets.service.device;

import com.sn.platform.module.assets.controller.admin.device.vo.HomeDeviceCountBySpaceRespVO;
import com.sn.platform.module.assets.controller.admin.device.vo.HomeDeviceStatusCountRespVO;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatusDTO;
import com.sn.platform.module.assets.service.device.dto.DeviceStatisticsResultDTO;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备报表统计 Service 接口
 * @date 2024/11/1
 */
public interface DeviceReportService {

    /**
     * 根据租户id和产品分类聚合统计设备在线数和总数
     * @param tenantId 租户id
     * @return 聚合统计结果
     */
    List<DeviceStatisticsResultDTO> getStatusTotal(Long tenantId);

    /**
     * 统计设备状态数
     * @return 统计结果
     */
    HomeDeviceStatusCountRespVO countStatusTotalHome();

    /**
     * 根据区域统计设备总数
     * @return 统计结果
     */
    HomeDeviceCountBySpaceRespVO countBySpace();

    /**
     * 统计设备状态，并确保所有指定的 deviceTypeCodes 都出现在结果中
     *
     * @param deviceTypeCodes 设备类型代码列表
     * @param tenantId        租户ID
     * @return 设备状态统计列表
     */
    List<DeviceBimStatusDTO> countDeviceStateByLocation(String tenantId, List<String> deviceTypeCodes);
}
