package com.sn.platform.module.assets.mqtt.consumer.business.device;

import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.service.business.BusinessEnergyFireDataService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class BusinessDeviceOnlineHandle implements ConsumerMessage {

    @Resource
    private BusinessEnergyFireDataService businessEnergyFireDataService;

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.BUSINESS_ENERGY_FIRE_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, BaseMessage message) {
        // 调用服务类处理消息
        businessEnergyFireDataService.handleMessage(message);
    }

}
