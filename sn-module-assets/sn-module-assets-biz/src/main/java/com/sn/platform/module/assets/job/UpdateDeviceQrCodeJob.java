package com.sn.platform.module.assets.job;

import com.sn.platform.module.assets.service.device.DeviceService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * @author ZHH
 * @description 更新设备二维码
 * @date 2024/1/29 10:23
 */
@Component
@Slf4j
public class UpdateDeviceQrCodeJob {

    @Resource
    private DeviceService deviceService;

    @XxlJob("upDateDeviceQrCodeJob")
    public void updateDeviceQrCodeJob(){
        try {
            deviceService.updateQrCode(null);
        }catch (Exception e){
            e.printStackTrace();
            log.error("根据第三方标识更新设备名称失败！！");
        }
    }
}
