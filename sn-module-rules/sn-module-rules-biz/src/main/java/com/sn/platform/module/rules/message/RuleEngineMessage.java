package com.sn.platform.module.rules.message;

import com.sn.platform.module.rules.enums.MessageTypeEnum;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

/**
 * <h1>规则引擎消息</h1>
 * @author laona
 * @since 2024/1/10
 */
@Data
@Slf4j
public class RuleEngineMessage extends Message {
    
    public MessageTypeEnum getMessageType() {
        return MessageTypeEnum.RULE_MESSAGE;
    }
}
