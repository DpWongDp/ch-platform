package com.sn.platform.module.assets.mqtt.consumer.business;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.api.driver.event.BizDataChangeDataEvent;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.mq.producer.EventRegisterEventProducer;
import jakarta.annotation.Resource;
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

    @Resource
    private EventRegisterEventProducer eventRegisterEventProducer;

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.BUSINESS_PERSONNEL_PASSAGE_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, Object message) {
        //TODO 待定处理业务逻辑
        this.handleBusinessData(topic, message);
    }

    /**
     * 处理业务数据
     *
     * @param topic   标识
     * @param message 消息
     */
    private void handleBusinessData(String topic, Object message) {
        BizDataChangeDataEvent data = JSONUtil.toBean(message.toString(), BizDataChangeDataEvent.class);
        // 推送
        EventSecurityMessage eventMessage = EventSecurityMessage.builder()
                .messageId(String.valueOf(data.getEventId()))
                .messageType(MessageTypeEnum.BIZ_MESSAGE)
                .payload(JSONUtil.toJsonStr(data))
                .typeCode(data.getTypeCode())
                .type(data.getType())
                .build();
        eventRegisterEventProducer.send(eventMessage);
    }
}
