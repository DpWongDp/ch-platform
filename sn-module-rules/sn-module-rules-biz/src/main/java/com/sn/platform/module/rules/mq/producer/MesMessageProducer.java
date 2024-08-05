package com.sn.platform.module.rules.mq.producer;

import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.exception.MQBrokerException;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.remoting.exception.RemotingException;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;

/**
 * <h1>MES 系统消息生产者</h1>
 *
 * @author laona
 * @since 2024/4/2
 */
@Slf4j
@Component
public class MesMessageProducer {
    
    @Resource
    private RocketMQTemplate rocketMQTemplate;
    
    /**
     * 发送即时消息
     *
     * @param topic   主题
     * @param payload 消息体(KV形式)
     * @return 成功返回 true
     */
    public Boolean sendMessage(String topic, Object payload) {
        long deliverTimeMs = System.currentTimeMillis();
        return sendTimingMessage(deliverTimeMs, topic, payload);
    }
    
    /**
     * 发送延时消息
     *
     * @param delayTimeMs 延时的时间(ms)
     * @param topic       主题
     * @param payload     消息体(KV形式)
     * @return 成功返回 true
     */
    public Boolean sendDelayMessage(Long delayTimeMs, String topic, Object payload) {
        Message message = new Message();
        message.setTopic(topic);
        message.setDelayTimeMs(delayTimeMs);
        // String 类型不需要处理
        if (payload instanceof String) {
            message.setBody(((String) payload).getBytes(StandardCharsets.UTF_8));
        }else if (payload instanceof JSONObject) {
            //  com.alibaba.fastjson.JSONObject
            message.setBody(((JSONObject) payload).toJSONString().getBytes(StandardCharsets.UTF_8));
        } else {
            message.setBody(JSONUtil.toJsonStr(payload).getBytes(StandardCharsets.UTF_8));
        }
        try {
            sendMessage(message);
        } catch (MQBrokerException | RemotingException | InterruptedException | MQClientException e) {
            log.error("发送失败: [{}]", e.getLocalizedMessage(), e);
            return false;
        }
        return true;
    }

    /**
     * 发送定时消息
     *
     * @param deliverTimeMs 时间戳(13位)
     * @param topic         主题
     * @param payload       消息体(KV形式)
     * @return 成功返回 true
     */
    public Boolean sendTimingMessage(Long deliverTimeMs, String topic, Object payload) {
        Message message = new Message();
        message.setTopic(topic);
        message.setDeliverTimeMs(deliverTimeMs);
        // String 类型不需要处理
        if (payload instanceof String) {
            message.setBody(((String) payload).getBytes(StandardCharsets.UTF_8));
        }else if (payload instanceof JSONObject) {
            //  com.alibaba.fastjson.JSONObject
            message.setBody(((JSONObject) payload).toJSONString().getBytes(StandardCharsets.UTF_8));
        } else {
            message.setBody(JSONUtil.toJsonStr(payload).getBytes(StandardCharsets.UTF_8));
        }
        try {
            sendMessage(message);
        } catch (MQBrokerException | RemotingException | InterruptedException | MQClientException e) {
            log.error("发送失败: [{}]", e.getLocalizedMessage(), e);
            return false;
        }
        return true;
    }

    /**
     * 发送消息
     *
     * @param message 消息，详细看 {@link Message}
     * @return 发送结果 {@link SendResult} 发送结果
     */
    public SendResult sendMessage(Message message)
            throws MQBrokerException, RemotingException, InterruptedException, MQClientException {
        return rocketMQTemplate.getProducer().send(message);
    }
}
