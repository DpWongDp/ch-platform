package com.sn.platform.module.rules.message;

import com.sn.platform.module.rules.enums.MessageTypeEnum;
import lombok.Data;

/**
 * 事件上报消息
 * @author laona
 * @since 2023/11/23
 */
@Data
public class EventMessage extends Message {
    
    public MessageTypeEnum getMessageType() {
        return MessageTypeEnum.EVENT_MESSAGE;
    }
}
