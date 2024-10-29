package com.sn.platform.framework.mqtt.message;

import com.sn.platform.framework.common.message.BaseMessage;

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
    void onMessage(String topic, BaseMessage message);

    /**
     * 获取用户信息
     * @param thingId 第三方标识
     * @return 用户信息
     */
    default BaseMessage getUserInfo(String thingId){
        // FIXME 注意：需要用户信息和租户信息的业务必须重写
        return null;
    };
}
