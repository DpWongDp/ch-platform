package com.sn.platform.module.assets.event.message.handler;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.device.DeviceStatusEnum;
import com.sn.platform.module.assets.event.message.DeviceStateMessageEvent;
import com.sn.platform.module.assets.service.device.DeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.Map;

import static com.sn.platform.module.assets.enums.device.DeviceStatusEnum.OFFLINE;

/**
 * 设备在线状态事件处理类
 * 主要用于处理设备在离线故障状态
 * @author LLD
 * @date 2024/7/17
 */
@Slf4j
@Component
public class DeviceStateMessageHandler {

    private final DeviceService deviceService;
    private final RedisUtil redisUtil;

    public DeviceStateMessageHandler(DeviceService deviceService, RedisUtil redisUtil) {
        this.deviceService = deviceService;
        this.redisUtil = redisUtil;
    }

    /**
     * 设备消息事件处理
     * @param event 事件entity
     */
    @Async("deviceMessageExecutor")
    @EventListener
    public void deviceMessageHandler(DeviceStateMessageEvent event){
        // 忽略租户
        TenantContextHolder.setIgnore(true);
        BaseMessage message = event.getMessage();
        // 根据第三方标识去查到平台对应的设备数据
        DeviceDO deviceDO = deviceService.getDeviceByThirdId(message.getThingId());
        if (ObjectUtil.isNull(deviceDO)) {
            log.warn("存在平台未录入的设备数据，设备第三方标识：[{}],消息丢弃：[{}]",message.getThingId(),
                    JSONUtil.toJsonStr(message));
            return;
        }
        if ("视频通道".equals(deviceDO.getProductName())){
            Map<String, Object> properties = (Map<String, Object>) event.getMessage().getPayload();
            Integer isOnline = (Integer) properties.get("isOnline");
            if (isOnline == 0){
                deviceDO.setState(OFFLINE.getValue());
                deviceService.updateDevice(deviceDO);
                redisUtil.del(RedisKeyConstants.DEVICE_STATUS + ":" + deviceDO.getId());
                log.info("设备 [{}] 离线，更新数据库记录为离线", message.getThingId());
                return;
            }
        }
        //只要有设备上报，就更新缓存
        boolean result = redisUtil.set(RedisKeyConstants.DEVICE_STATUS + ":" + deviceDO.getId(),
                deviceDO.getState(),
                3600 + RandomUtil.randomInt(100)
        );
        if (!result){
            log.warn("redis异常，Key新增失败，设备id：[{}]，上报信息为：[{}]",deviceDO.getId(),message);
        }
        // 离线优先级最高，其次故障，最后在线
        if(!DeviceStatusEnum.ONLINE.getValue().equals(deviceDO.getState())){
            deviceDO.setState(DeviceStatusEnum.ONLINE.getValue());
            deviceService.updateDevice(deviceDO);
            // 更新数据则删除缓存
            redisUtil.del(RedisKeyConstants.DEVICE_INFO + ":" + deviceDO.getThirdId());
        }
    }

}
