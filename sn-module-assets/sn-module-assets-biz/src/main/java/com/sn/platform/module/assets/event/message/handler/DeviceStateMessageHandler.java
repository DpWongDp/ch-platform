package com.sn.platform.module.assets.event.message.handler;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.device.DeviceStatusEnum;
import com.sn.platform.module.assets.event.message.DeviceStateMessageEvent;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 设备在线状态事件处理类
 * 主要用于处理设备在离线故障状态
 * @author LLD
 * @date 2024/7/17
 */
@Slf4j
@Component
public class DeviceStateMessageHandler {

    private final DeviceMapper deviceMapper;

    @Resource
    private RedisUtil redisUtil;

    public DeviceStateMessageHandler(DeviceMapper deviceMapper) {
        this.deviceMapper = deviceMapper;
    }

    /**
     * 设备消息事件处理
     * @param event 事件entity
     */
    @Async("taskExecutor")
    @EventListener
    public void deviceMessageHandler(DeviceStateMessageEvent event){
        BaseMessage message = event.getMessage();
        // FIXME: 这里需要每次都对设备进行一个查询，可以考虑将设备信息缓存到Redis
        // 根据第三方标识去查到平台对应的设备数据
        DeviceDO deviceDO = getDeviceByUnclearCode(message.getThingId());
        if (ObjectUtil.isNull(deviceDO)) {
            log.warn("存在平台未录入的设备数据，设备第三方标识：[{}],消息丢弃：[{}]",message.getThingId(),
                    JSONUtil.toJsonStr(message));
            return;
        }
        //只要有设备上报，就更新缓存
        boolean result = redisUtil.set(RedisKeyConstants.DEVICE_STATUS + ":" + deviceDO.getId(),
                deviceDO.getState(),
                600
        );
        if (!result){
            log.warn("redis异常，Key新增失败，设备id：[{}]，上报信息为：[{}]",deviceDO.getId(),message);
        }
        // 离线优先级最高，其次故障，最后在线
        if(!DeviceStatusEnum.ONLINE.getValue().equals(deviceDO.getState())){
            deviceDO.setState(DeviceStatusEnum.ONLINE.getValue());
            deviceMapper.updateById(deviceDO);
        }
    }

    /**
     * 通过未知 code 查询设备信息
     *
     * @param code deviceCode 或者 thirdId (部分设备不存在设备编号或者三方 ID )
     * @return 设备信息
     */
    private DeviceDO getDeviceByUnclearCode(String code) {
        return deviceMapper.selectOne(
                Wrappers.<DeviceDO>lambdaQuery()
                        .eq(DeviceDO::getDeviceCode, code)
                        .or()
                        .eq(DeviceDO::getThirdId, code)
                        .last("limit 1"));
    }
}
