package com.sn.platform.module.rule.domain.message;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.rule.enums.MessageTypeEnum;

import java.util.Map;

/**
 * <h1>基础消息模型</h1>
 * @author laona
 * @since 2023/11/22
 */
public interface BaseMessage {
    
    /**
     * 获取消息ID
     */
    String getMessageId();
    
    /**
     * 获取属性ID
     */
    String getThingId();
    
    /**
     * 获取消息类型
     * @return {@link MessageTypeEnum} 消息类型枚举
     */
    default MessageTypeEnum getMessageType() {
        return MessageTypeEnum.UNKNOWN_MESSAGE;
    }
    
    /**
     * 获取消息内容(json格式)
     * <pre>
     *     {@code
     *          {
     *              "thingId": "1703948342276952064",
     *              "messageId": "d5071aee451568ee85937b61238e420",
     *              "messageType": "消息类型",
     *              "payload": {
     *                  "geo": "110.784568,11.404040",
     *                  "wet": 32.0,
     *                  "temp": 29.6
     *              }
     *          }
     *     }
     * </pre>
     */
    Map<String, Object> getPayload();
    
    /**
     * 获取时间戳
     * @return 13位时间戳
     */
    Long getTimestamp();
    
    /**
     * 当前消息验证
     */
    default Boolean validate() {
        if (StrUtil.isBlank(getThingId())) {
            throw new IllegalArgumentException("illegal message, thing id is null");
        }
        if (MapUtil.isEmpty(getPayload())) {
            throw new IllegalArgumentException("illegal message, message content is blank");
        }
        if (ObjectUtil.isNull(getMessageType())) {
            throw new IllegalArgumentException("message type is null");
        }
        return true;
    }
    
    
    /**
     * 当前消息验证
     * thingId,payload,messageType 均不为空
     * @return 非法消息->false, 合法消息->true
     */
    default Boolean isLegalParam() {
        return StrUtil.isNotBlank(getThingId())
                && MapUtil.isNotEmpty(getPayload())
                && ObjectUtil.isNotNull(getMessageType());
    }
}
