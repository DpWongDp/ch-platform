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

    /**
     * QoS, 默认 0
     * <pre>
     * QoS级别选择建议:
     *
     * QoS 0: 适用于高频率、允许丢失的数据（如传感器实时监控）
     * QoS 1: 适用于大多数业务场景，保证送达但可能重复
     * QoS 2: 适用于关键业务数据，如支付、配置变更等
     * 性能与QoS关系:
     *
     * QoS级别越高，消息处理的开销越大
     * 在高并发场景下，应当权衡QoS级别与系统性能
     * 优化建议:
     *
     * 为不同类型的消息配置不同的QoS级别
     * 为消费者提供自定义QoS的能力
     * 实现合理的重试和死信队列机制
     * 增加性能监控，确保消息处理效率
     * </pre>
     */
    default Integer getQoS() {
        return 2;
    }
}
