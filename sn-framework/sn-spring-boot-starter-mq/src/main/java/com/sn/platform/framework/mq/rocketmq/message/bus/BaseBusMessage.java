package com.sn.platform.framework.mq.rocketmq.message.bus;

import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

/**
 * <h1>基础消息模型</h1>
 * @author ZHH
 * @since 2023/11/22
 */
public interface BaseBusMessage {
    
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
    MessageTypeEnum getMessageType();
    
    /**
     * 获取消息内容(json格式)
     */
    String getPayload();
    
    /**
     * 当前消息验证
     */
    default void validate() {
        if (StringUtils.isBlank(getThingId())) {
            throw new IllegalArgumentException("illegal message, thing id is null");
        }
        if (StringUtils.isBlank(getPayload())) {
            throw new IllegalArgumentException("illegal message, message content is blank");
        }
        if (Objects.isNull(getMessageType())) {
            throw new IllegalArgumentException("message type is null");
        }
    }
    
    /**
     * 处理当前消息方法
     */
    void process();
}
