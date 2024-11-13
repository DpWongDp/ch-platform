package com.sn.platform.module.assets.mqtt.consumer.business.parking;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.enums.AssetsTopicConstants;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.mq.producer.ParkingMessageProducer;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 停车场业务数据处理类
 * @date 2024/11/12
 */
@Slf4j
@Component
public class BusinessParkingDataHandle implements ConsumerMessage {

    @Value("${defaultPrefix}")
    private String defaultPrefix;

    @Resource
    private ParkingMessageProducer parkingMessageProducer;

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.BUSINESS_CAR_PASSAGE_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, BaseMessage message) {
        //所有停车场数据都是上报到这里的
        handleParkingData(message);
    }

    private void handleParkingData(BaseMessage message){
        if (ObjectUtil.isNull(message)){
            log.warn("[BusinessParkingDataHandle]-停车场信息上报数据为空，丢弃！");
            return;
        }
        if (ObjectUtil.isNull(message.getPayload())){
            log.warn("[BusinessParkingDataHandle]-停车场信息上报数据解析失败，消息丢弃:[{}]", JSONUtil.toJsonStr(message));
            return;
        }
        String payload = message.getPayload().toString();
        if (!JSONUtil.isTypeJSONObject(payload)){
            log.warn("[BusinessParkingDataHandle]-停车场消息上报数据解析失败，消息丢弃:[{}]", JSONUtil.toJsonStr(message));
        }
        String topic = defaultPrefix + AssetsTopicConstants.PARKING_MESSAGE_PRODUCER;
        parkingMessageProducer.sendMessage(topic,JSONUtil.toJsonStr(message));
    }

}
