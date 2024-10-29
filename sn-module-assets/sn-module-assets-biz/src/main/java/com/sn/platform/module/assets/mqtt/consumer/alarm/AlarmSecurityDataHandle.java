package com.sn.platform.module.assets.mqtt.consumer.alarm;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.api.driver.event.AlarmDataEventData;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.mq.producer.EventRegisterEventProducer;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 安全模块告警数据处理类
 * @author LLD
 * @date 2024/10/28
 */
@Slf4j
@Component
public class AlarmSecurityDataHandle implements ConsumerMessage {

    @Resource
    private EventRegisterEventProducer eventRegisterEventProducer;

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.ALARM_SECURITY_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, Object message) {
        //TODO 待定处理报警数据
        this.handleAlarmData(topic, message);
    }

    /**
     * 处理报警数据
     *
     * @param topic   标识
     * @param message 消息
     */
    private void handleAlarmData(String topic, Object message) {
        AlarmDataEventData data = JSONUtil.toBean(message.toString(), AlarmDataEventData.class);
        // 事件推送
        EventSecurityMessage eventMessage = EventSecurityMessage.builder()
                .messageId(String.valueOf(data.getEventId()))
                .messageType(MessageTypeEnum.EVENT_MESSAGE)
                .payload(JSONUtil.toJsonStr(data))
                .type(data.getType())
                .typeCode(data.getTypeCode())
                .build();
        eventRegisterEventProducer.send(eventMessage);
    }
}
