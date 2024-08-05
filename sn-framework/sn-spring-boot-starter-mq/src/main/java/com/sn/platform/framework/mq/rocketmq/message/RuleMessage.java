package com.sn.platform.framework.mq.rocketmq.message;

import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <h1>规则引擎处理消息</h1>
 * 不采用实现 RemoteApplicationEvent 原因：
 * 1. 需要规避服务宕机导致无没有消费
 * 2. springCloudBus 队列消息过去不好排查
 * 3. 需要区分不同的消费者组 (可解决 1 产生的问题)
 * @author laona
 * @since 2024/3/22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RuleMessage implements BaseMessage {
    /**
     * 消息ID
     */
    private String messageId;
    /**
     * 当前设备唯一标识(deviceId/deviceCode)
     */
    private String thingId;
    /**
     * 消息类型枚举类 {@link MessageTypeEnum}
     */
    private MessageTypeEnum messageType;
    /**
     * 消息体 {"物模型编码": "属性值"}
     * <p>
     *     {"TEMP": "24", ""}
     * <p>
     */
    private String payload;
    /**
     * 当前消息产生时间戳
     */
    private Long timestamp;

}
