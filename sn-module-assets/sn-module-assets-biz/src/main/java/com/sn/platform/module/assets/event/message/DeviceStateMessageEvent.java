package com.sn.platform.module.assets.event.message;

import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

import java.io.Serializable;

/**
 * 设备状态消息事件类，用于统一处理设备状态事件
 * @author LLD
 * @date 2024/7/17
 */
@Setter
@Getter
public class DeviceStateMessageEvent extends ApplicationEvent implements Serializable {

    private static final long serialVersionUID = -3026819725198148410L;

    public DeviceStateMessageEvent() {
        super(serialVersionUID);
    }

    /**
     * 消息ID
     */
    private String messageId;

    /**
     * 消息类型
     */
    private MessageTypeEnum messageType;

    /**
     * 原始数据
     */
    private DeviceDataChangeVO payload;

    public static DeviceStateMessageEvent of(String messageId, MessageTypeEnum messageType,DeviceDataChangeVO payload){
        DeviceStateMessageEvent event = new DeviceStateMessageEvent();
        event.setMessageId(messageId);
        event.setMessageType(messageType);
        event.setPayload(payload);
        return event;
    }

}
