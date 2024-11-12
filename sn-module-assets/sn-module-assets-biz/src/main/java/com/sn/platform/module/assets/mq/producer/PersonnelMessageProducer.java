package com.sn.platform.module.assets.mq.producer;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.exception.MQBrokerException;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.client.producer.MQProducer;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.remoting.exception.RemotingException;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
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
@SuppressWarnings("Duplicates")
public class PersonnelMessageProducer {

    @Resource
    private RocketMQTemplate mqTemplate;


    public SendResult sendMessage(String topic, String body){
        if (StrUtil.isBlank(topic) || StrUtil.isBlank(body)){
            //没有主题或数据，不上报
            log.error("人员通行数据推送失败(assets->security),数据缺失！topic=[{}],body=[{}]",topic,body);
            throw ServiceExceptionUtil.exception("人员通行数据推送失败!");
        }
        Message message = new Message();
        message.setTopic(topic);
        message.setBody(body.getBytes(StandardCharsets.UTF_8));
        try {
            return getMQProducer().send(message);
        } catch (MQClientException | RemotingException | MQBrokerException | InterruptedException e) {
            log.error("人员通行数据推送失败(assets->security),异常消息: [{}], 消息体:[{}]", e.getMessage(), body);
            throw ServiceExceptionUtil.exception("人员通行数据推送失败!");
        }
    }

    /**
     * 获取生产者
     */
    private MQProducer getMQProducer() {
        return mqTemplate.getProducer();
    }
}
