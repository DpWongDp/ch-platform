package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.enums.device.DeviceStatusEnum;
import com.sn.platform.module.cockpit.service.device.DeviceStatusBatchProcessor;
import jakarta.annotation.security.PermitAll;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@AllArgsConstructor
@RequestMapping("/cockpit/bim")
public class DeviceWebHookController {

    private final DeviceApi deviceApi;
    private final DeviceStatusBatchProcessor batchProcessor;

    @PostMapping(value = "/online/handler")
    @PermitAll
    public void deviceOnlineHandler(@RequestBody String msg){
        log.debug("接收到设备状态消息：{}", msg);

        // 异步处理，立即返回
        processDeviceStatusAsync(msg);
    }

    @Async("deviceStatusExecutor")
    public void processDeviceStatusAsync(String msg) {
        try {
            JSONObject jsonObject = JSONUtil.parseObj(msg);
            String event = jsonObject.getStr("event");
            String clientId = jsonObject.getStr("clientid");
            Long timestamp = jsonObject.getLong("timestamp");

            if ("client.connected".equals(event)) {
                batchProcessor.addStatusChange(clientId, DeviceStatusEnum.ONLINE.getValue(), timestamp);
                log.debug("设备上线事件加入队列 - ClientID: {}", clientId);
            } else if ("client.disconnected".equals(event)) {
                batchProcessor.addStatusChange(clientId, DeviceStatusEnum.OFFLINE.getValue(), timestamp);
                log.debug("设备离线事件加入队列 - ClientID: {}", clientId);
            } else {
                log.warn("未知的事件类型: {}", event);
            }
        } catch (Exception e) {
            log.error("处理设备状态消息异常", e);
        }
    }
}
