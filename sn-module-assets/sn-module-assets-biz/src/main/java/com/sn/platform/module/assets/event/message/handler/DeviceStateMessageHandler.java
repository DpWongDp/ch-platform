package com.sn.platform.module.assets.event.message.handler;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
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

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 设备在线状态事件处理类
 * 主要用于处理设备在离线故障状态
 * @author LLD
 * @date 2024/7/17
 */
@Slf4j
@Component
public class DeviceStateMessageHandler {

    /**
     * message 中 properties 中属性的 key (获得值为物模型编号)
     */
    private static final String ATTR = "attr";
    /**
     * message 中 properties 中属性值的 key (获得值为物模型属性值，即上报值)
     */
    private static final String VALUE = "value";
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
        DeviceDataChangeVO payload = event.getPayload();
        // FIXME: 这里需要每次都对设备进行一个查询，可以考虑将设备信息缓存到Redis
        // 根据第三方标识去查到平台对应的设备数据
        DeviceDO deviceDO = getDeviceByUnclearCode(payload.getDeviceCode());
        if (ObjectUtil.isNull(deviceDO)) {
            log.warn("存在平台未录入的设备数据，设备第三方标识：[{}],消息丢弃：[{}]",payload.getDeviceCode(),
                    JSONUtil.toJsonStr(payload));
            return;
        }
        //只要有设备上报，就更新缓存
        boolean result = redisUtil.set(RedisKeyConstants.DEVICE_STATUS + ":" + deviceDO.getId(),
                deviceDO.getState(),
                600
        );
        if (!result){
            log.warn("redis异常，Key新增失败，设备id：[{}]，上报信息为：[{}]",deviceDO.getId(),payload);
        }
        // 离线优先级最高，其次故障，最后在线
        if(!DeviceStatusEnum.ONLINE.getValue().equals(deviceDO.getState())){
            deviceDO.setState(DeviceStatusEnum.ONLINE.getValue());
            deviceMapper.updateById(deviceDO);
        }
        List<Map<String, Object>> properties = payload.getProperties();
        if(null != properties && properties.size() > 0){
            // 检查上报属性中是否存在故障和离线上报，有则更改状态
            if(!DeviceStatusEnum.FAULT.getValue().equals(deviceDO.getState())){
                List<Map<String, Object>> prop = properties.stream()
                        .filter(p -> p.get(ATTR).equals(DeviceStatusEnum.ONLINE.getValue())
                                && p.get(VALUE).equals(String.valueOf(DeviceStatusEnum.FAULT.getKey())))
                        .collect(Collectors.toList());
                if(prop.size() > 0){
                    deviceDO.setState(DeviceStatusEnum.FAULT.getValue());
                    deviceMapper.updateById(deviceDO);
                }
            }

            if(!DeviceStatusEnum.OFFLINE.getValue().equals(deviceDO.getState())){
                List<Map<String, Object>> prop = properties.stream()
                        .filter(p -> p.get(ATTR).equals(DeviceStatusEnum.ONLINE.getValue())
                                && p.get(VALUE).equals(String.valueOf(DeviceStatusEnum.OFFLINE.getKey())))
                        .collect(Collectors.toList());
                if(prop.size() > 0){
                    deviceDO.setState(DeviceStatusEnum.OFFLINE.getValue());
                    deviceMapper.updateById(deviceDO);
                }
            }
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
