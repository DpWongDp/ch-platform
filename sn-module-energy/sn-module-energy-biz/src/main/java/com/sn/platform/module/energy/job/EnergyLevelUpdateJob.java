package com.sn.platform.module.energy.job;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceTenantRespDTO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

/**
 * 仪表层级更新任务,更新设备名称
 * */
@Component
public class EnergyLevelUpdateJob {

    @Resource
    private DeviceApi deviceApi;
    @Resource
    private DeviceLevelMapper deviceLevelMapper;
    private static final String ELECTRIC_PRODUCT = "DL-DB";
    private static final String ELECTRIC_METER = "electricityMeter";
    private static final String WATER_METER = "waterMeter";

    /**
     * 解决设备名称修改了，没有同步到仪表层级
     * */
    @XxlJob("executeUpdateDeviceName")
    public void executeUpdateDeviceName() {
        List<String> productCodes = Arrays.asList(ELECTRIC_PRODUCT, ELECTRIC_METER,WATER_METER);
        CommonResult<List<DeviceTenantRespDTO>> result = deviceApi.getDeviceByProductCodeIgnoreTenant(productCodes);
        List<DeviceTenantRespDTO> devices = result.getCheckedData();
        if(devices == null) return;
        List<DeviceLevelDO> deviceLevelDOList = deviceLevelMapper.selectList();
        for (DeviceLevelDO deviceLevelDO : deviceLevelDOList) {
            for (DeviceTenantRespDTO device : devices) {
                if(device.getId().equals(deviceLevelDO.getDeviceId()) && device.getDeviceCode().equals(deviceLevelDO.getDeviceCode())){
                    deviceLevelDO.setDeviceName(device.getDeviceName());
                    deviceLevelMapper.updateDeviceName(deviceLevelDO);
                }
            }
        }
    }
}
