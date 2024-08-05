package com.sn.platform.module.rules.mq.producer;

import cn.hutool.core.lang.Assert;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.exception.MQBrokerException;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.client.producer.MQProducer;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.remoting.exception.RemotingException;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.stereotype.Component;
import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
/**
 * <h1> MQ 定时/延时消息生产者</h1>
 *
 * @author laona
 * @since 2024/4/18
 */
@Slf4j
@Component
@SuppressWarnings("Duplicates")
public class RuleConfigRespTimeMessageProducer {

    @Resource
    private RocketMQTemplate rocketMQTemplate;


    /**
     * 发送定时/延时消息(指定延迟时间)
     *
     * @param topic       主题
     * @param body        消息体( JSON 格式字符串)
     * @param delayTimeMs 指定延迟时间(ms), [0, 259200000] (3天)
     * @return {@link SendResult} 发送结果
     */
    public SendResult sendDelayMessage(String topic, String body, Long delayTimeMs) {
        return this.sendDelayMessage(topic, null, null, body, delayTimeMs);
    }

    /**
     * 发送定时/延时消息(指定延迟时间)
     *
     * @param topic       主题
     * @param tag         标签
     * @param key         关键字
     * @param body        消息体( JSON 格式字符串)
     * @param delayTimeMs 指定延迟时间(ms), [0, 259200000] (3天)
     * @return {@link SendResult} 发送结果
     */
    public SendResult sendDelayMessage(String topic, String tag, String key, String body, Long delayTimeMs) {

        Assert.notBlank(topic, () -> ServiceExceptionUtil.exception("topic is blank"));
        Assert.notBlank(body, () -> ServiceExceptionUtil.exception("body is blank"));
        Assert.notNull(delayTimeMs, () -> ServiceExceptionUtil.exception("delayTimeMs is null"));
        Assert.checkBetween(delayTimeMs, -1, 3 * 24 * 60 * 60 * 1000L, () -> ServiceExceptionUtil.exception("delayTimeMs out of range[0, 259200000]"));

        Message message = new Message();
        message.setTopic(topic);
        message.setDelayTimeMs(delayTimeMs);
        message.setBody(body.getBytes(StandardCharsets.UTF_8));
        Optional.ofNullable(tag).ifPresent(message::setTags);
        Optional.ofNullable(key).ifPresent(message::setKeys);

        try {
            return getMQProducer().send(message);
        } catch (MQClientException | RemotingException | MQBrokerException | InterruptedException e) {
            log.error("发送定时消息失败: [{}], [{}]", e.getLocalizedMessage(), body, e);
            throw ServiceExceptionUtil.exception("send delay message error");
        }
    }


    /**
     * 发送定时/延时消息(指定投递时间)
     *
     * @param topic         主题
     * @param body          消息体( JSON 格式字符串)
     * @param deliverTimeMs 投递消息时间戳(ms)
     * @return {@link SendResult} 发送结果
     */
    public SendResult sendDeliverMessage(String topic, String body, Long deliverTimeMs) {
        return this.sendDeliverMessage(topic, null, null, body, deliverTimeMs);
    }

    /**
     * 发送定时/延时消息(指定投递时间)
     *
     * @param topic         主题
     * @param tag           标签
     * @param key           关键字
     * @param body          消息体( JSON 格式字符串)
     * @param deliverTimeMs 投递消息时间戳(ms)
     * @return {@link SendResult} 发送结果
     */
    public SendResult sendDeliverMessage(String topic, String tag, String key, String body, Long deliverTimeMs) {

        Assert.notBlank(topic, () -> ServiceExceptionUtil.exception("topic is blank"));
        Assert.notBlank(body, () -> ServiceExceptionUtil.exception("body is blank"));
        Assert.notNull(deliverTimeMs, () -> ServiceExceptionUtil.exception("deliverTimeMs is null"));

        Message message = new Message();
        message.setTopic(topic);
        message.setDeliverTimeMs(deliverTimeMs);
        message.setBody(body.getBytes(StandardCharsets.UTF_8));
        Optional.ofNullable(tag).ifPresent(message::setTags);
        Optional.ofNullable(key).ifPresent(message::setKeys);

        try {
            return getMQProducer().send(message);
        } catch (MQClientException | RemotingException | MQBrokerException | InterruptedException e) {
            log.error("发送定时消息失败: [{}], [{}]", e.getLocalizedMessage(), body, e);
            throw ServiceExceptionUtil.exception("send delay message error");
        }
    }

    /**
     * 获取生产者
     */
    private MQProducer getMQProducer() {
        return rocketMQTemplate.getProducer();
    }

}
