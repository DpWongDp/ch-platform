package com.sn.platform.module.rules.message;

import com.sn.platform.module.rules.enums.MessageTypeEnum;
import lombok.Data;

/**
 * 未知消息
 * @author laona
 * @since 2023/11/23
 */
@Data
public class UnknownMessage extends Message {
    
    public MessageTypeEnum getMessageType() {
        return MessageTypeEnum.UNKNOWN_MESSAGE;
    }
}
