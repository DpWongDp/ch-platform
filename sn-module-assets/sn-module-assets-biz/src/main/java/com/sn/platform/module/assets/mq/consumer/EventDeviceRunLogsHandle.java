package com.sn.platform.module.assets.mq.consumer;

import com.sn.platform.framework.mq.rocketmq.message.DeviceMessage;
import com.sn.platform.module.assets.service.devicemodelhis.DeviceModelHisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * 设备运行日志处理类
 * @author lg
 */
@Component
@Slf4j
public class EventDeviceRunLogsHandle {
    @Resource
    private DeviceModelHisService deviceModelHisService;

    @EventListener
    public void onEvent(DeviceMessage message) {
        try {
            deviceModelHisService.createModelHis(message);
        } catch (Exception e) {
            log.error("设备属性入库失败!{}", e.getMessage());
        }
    }
}
