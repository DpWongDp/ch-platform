package com.sn.platform.module.cockpit.service.convenientPassage.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceTenantRespDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.cockpit.service.convenientPassage.BimConvenientPassageService;
import com.sn.platform.module.security.api.personnelaccess.PersonnelAccessReportApi;
import com.sn.platform.module.security.api.personnelaccess.dto.ComeGoStatisticsDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: bim-便捷通行分析 Service 接口实现类
 * @date 2025/1/3
 */
@Service
public class BimConvenientPassageServiceImpl implements BimConvenientPassageService {

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private SpaceApi spaceApi;

    @Resource
    private PersonnelAccessReportApi personnelAccessReportApi;

    @Override
    public ComeGoStatisticsDTO countComeGoStatistics(String deviceLocationCode) {
        //查出所有门禁设备
        List<DeviceTenantRespDTO> deviceList = deviceApi.getDeviceIgnoreTenant("doorSystem").getCheckedData();
        List<String> deviceIdList = new ArrayList<>();
        //根据区域过滤
        if (StrUtil.isNotBlank(deviceLocationCode)) {
            SpaceRespDTO spaceRespDTO = spaceApi.getSpaceByCode(deviceLocationCode).getCheckedData();
            if (ObjectUtil.isNotNull(spaceRespDTO)) {
                deviceList = deviceList.stream()
                        .filter(device -> String.valueOf(spaceRespDTO.getId()).equals(device.getSpaceId()))
                        .toList();
                deviceIdList = deviceList.stream().map(DeviceTenantRespDTO::getId).toList();
            }
        }
        //统计
        return personnelAccessReportApi.getComeGoStatisticsByDeviceIdList(deviceIdList).getCheckedData();
    }
}
