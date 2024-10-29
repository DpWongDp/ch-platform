package com.sn.platform.module.assets.mqtt.consumer.realtime;// package com.sn.platform.module.assets.mqtt.consumer.message;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.api.driver.event.JetlinksMessage;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.event.message.DeviceMessageEvent;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.core.Map;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;


/**
 * 实时属性数据处理类
 */
@Slf4j
@Component
public class RealTimePropertiesDataHandle implements ConsumerMessage {

    @Resource
    @Lazy
    private ApplicationEventPublisher publisher;

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.REAL_TIME_PROPERTIES_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, Object message) {
        // 处理实时属性消息
        this.handleRealTimeData(topic, message);
    }

    /**
     * 处理实时数据
     *
     * @param topic   标识
     * @param message 消息
     */
    private void handleRealTimeData(String topic, Object message) {
        // PresentDataEvent presentDataEvent = JSON.parseObject(message.toString(), PresentDataEvent.class);
        JetlinksMessage jetlinksMessage = JSON.parseObject((String) message, JetlinksMessage.class);
        if (ObjectUtil.isNull(jetlinksMessage)) {
            log.warn("设备实时数据上报数据解析失败，消息丢弃：[{}]", JSONUtil.toJsonStr(jetlinksMessage));
            return;
        }
        // DeviceDataChangeVO payload = JSON.parseObject(jetlinksMessage, DeviceDataChangeVO.class);
        // if (ObjectUtil.isNull(payload)) {
        //     log.warn("设备实时数据上报原始内容解析失败，消息丢弃：[{}]", JSONUtil.toJsonStr(payload));
        //     return;
        // }
        // 通知设备上线
        // publisher.publishEvent(DeviceStateMessageEvent.of(String.valueOf(presentDataEvent.getEventId()),
        //                 MessageTypeEnum.REPORT_MESSAGE, payload));

        // 通知设备上报数据处理
        DeviceDataChangeVO payload = new DeviceDataChangeVO();
        payload.setDeviceCode(jetlinksMessage.getDeviceId());
        payload.setProperties(jetlinksMessage.getProperties().entrySet().stream().map(es -> Map.of(es.getKey(), es.getValue())).toList());
        DeviceMessageEvent deviceMessageEvent = DeviceMessageEvent.of(jetlinksMessage.getTraceparent(),
                MessageTypeEnum.REPORT_MESSAGE,
                payload,
                null);
        publisher.publishEvent(deviceMessageEvent);
    }

}
