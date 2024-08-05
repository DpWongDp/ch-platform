package com.sn.platform.framework.mq.rocketmq.message;

import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import lombok.Data;

/**
 * 未知消息
 * @author  
 * @since 2023/11/23
 */
@Data
public class UnknownMessage implements BaseMessage {
    
    private String messageId;
    private String thingId;
    private MessageTypeEnum messageType;
    private String payload;
    /**
     * 当前消息产生时间戳
     */
    private Long timestamp;
    
    public MessageTypeEnum getMessageType() {
        return MessageTypeEnum.UNKNOWN_MESSAGE;
    }
    
}
