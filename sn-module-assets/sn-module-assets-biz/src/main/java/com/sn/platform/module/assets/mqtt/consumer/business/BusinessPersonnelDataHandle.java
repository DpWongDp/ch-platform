package com.sn.platform.module.assets.mqtt.consumer.business;

import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 人员通行业务数据处理类
 * @author LLD
 * @date 2024/10/28
 */
@Slf4j
@Component
public class BusinessPersonnelDataHandle implements ConsumerMessage {

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.BUSINESS_PERSONNEL_PASSAGE_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, BaseMessage message) {
        //TODO 待定处理业务逻辑
    }

}
