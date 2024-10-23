package com.sn.platform.module.rule.domain.message;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rule.enums.MessageTypeEnum;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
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
public class CustomMessage implements BaseMessage, Serializable {
    @Serial
    private static final long serialVersionUID = -1615070133263173972L;
    private String messageId;
    private String thingId;
    private MessageTypeEnum messageType;
    private Map<String, Object> payload;
    private Long timestamp;
    
    @Override
    public Boolean validate() {
        return StrUtil.isNotBlank(getThingId()) && MapUtil.isNotEmpty(getPayload());
    }
    
    public MessageTypeEnum getMessageType() {
        return MessageTypeEnum.RULE_MESSAGE;
    }
    
    @Override
    public String toString() {
        return JSONUtil.toJsonStr(this);
    }
}
