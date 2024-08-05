package com.sn.platform.module.rules.message;

import com.sn.platform.module.rules.enums.MessageTypeEnum;
import lombok.*;

import java.util.Map;

/**
 * @author laona
 * @since 2024/1/15
 */
@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Message implements BaseMessage {
    
    private String messageId;
    private String thingId;
    private MessageTypeEnum messageType;
    private Map<String, Object> payload;
    private Long timestamp;
    
    public MessageTypeEnum getMessageType() {
        return MessageTypeEnum.RULE_MESSAGE;
    }
}
