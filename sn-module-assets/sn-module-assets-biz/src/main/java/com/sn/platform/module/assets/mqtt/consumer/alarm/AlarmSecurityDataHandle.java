package com.sn.platform.module.assets.mqtt.consumer.alarm;

import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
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

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.ALARM_SECURITY_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, BaseMessage message) {
        //TODO 待定处理报警数据
    }

}
