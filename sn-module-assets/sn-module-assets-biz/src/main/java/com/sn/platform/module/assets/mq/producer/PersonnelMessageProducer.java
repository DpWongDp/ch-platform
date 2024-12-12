package com.sn.platform.module.assets.mq.producer;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.module.assets.api.device.dto.PersonnelAccessMessageDTO;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.exception.MQBrokerException;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.client.producer.MQProducer;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.remoting.exception.RemotingException;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行数据MQ生产者
 * @date 2024/11/6
 */
@Slf4j
@Component
@RequiredArgsConstructor
@SuppressWarnings("Duplicates")
public class PersonnelMessageProducer {

    private final String HEADERS_TOPIC_KEY = "rocketmq_TOPIC";
    private final StreamBridge streamBridge;

    public void sendMessage(PersonnelAccessMessageDTO message) {
        // FIXME: 固定 topic，因为整个系统唯一。
        Message<PersonnelAccessMessageDTO> payload = MessageBuilder.withPayload(message).build();
        streamBridge.send("personnelMessageProducer-out-0", payload);
        log.info("[PersonnelMessageProducer] send message to binding({}), topic: [{}], with payload: [{}]",
                payload.getHeaders().getId(), payload.getHeaders().get(HEADERS_TOPIC_KEY),payload.getPayload());
    }
}
