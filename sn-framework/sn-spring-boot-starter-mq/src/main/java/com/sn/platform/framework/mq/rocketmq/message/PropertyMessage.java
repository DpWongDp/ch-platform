package com.sn.platform.framework.mq.rocketmq.message;

import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * 属性上报消息
 * @author  
 * @since 2023/11/23
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PropertyMessage implements BaseMessage {

    /**
     * 消息Id
     */
    private String messageId;
    /**
     * 业务Id
     */
    private String thingId;
    /**
     * 消息类型
     */
    private MessageTypeEnum messageType;
    /**
     * 原始数据
     */
    private String payload;
    /**
     * 当前消息产生时间戳
     */
    private Long timestamp;
    /**
     * 扩展字段，用于可能会有其他用途
     */
    private Map<String, Object> extendField;
    
    @Override
    public MessageTypeEnum getMessageType() {
        return MessageTypeEnum.PROPERTY_MESSAGE;
    }
    
}
