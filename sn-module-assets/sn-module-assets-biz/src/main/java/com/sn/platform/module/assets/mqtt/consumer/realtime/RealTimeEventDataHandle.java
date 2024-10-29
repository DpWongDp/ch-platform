package com.sn.platform.module.assets.mqtt.consumer.realtime;// package com.sn.platform.module.assets.mqtt.consumer.message;

import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


/**
 * 实时事件数据处理类
 */
@Slf4j
@Component
public class RealTimeEventDataHandle implements ConsumerMessage {


    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.REAL_TIME_EVENT_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, BaseMessage message) {
        //TODO 处理实时事件消息
    }

    @Override
    public BaseMessage getUserInfo(String thingId) {
        return ConsumerMessage.super.getUserInfo(thingId);
    }
}
