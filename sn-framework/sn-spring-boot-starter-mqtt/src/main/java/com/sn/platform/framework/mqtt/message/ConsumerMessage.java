package com.sn.platform.framework.mqtt.message;

/**
 * 消费者接口服务类
 * @author LLD
 * @date 2024/10/28
 */
public interface ConsumerMessage {

    /**
     * 订阅的Topic
     * @return topic
     */
    String subscribeTopic();

    /**
     * 消息处理
     * @param topic 主题
     * @param message 消息
     */
    void onMessage(String topic, Object message);
}
