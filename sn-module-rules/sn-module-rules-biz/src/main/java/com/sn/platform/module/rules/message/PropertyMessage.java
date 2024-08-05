package com.sn.platform.module.rules.message;

import com.sn.platform.module.rules.enums.MessageTypeEnum;
import lombok.Data;

/**
 * 属性上报消息
 * @author laona
 * @since 2023/11/23
 */
@Data
public class PropertyMessage extends Message {
    
    public MessageTypeEnum getMessageType() {
        return MessageTypeEnum.PROPERTY_MESSAGE;
    }
}
