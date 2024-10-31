package com.sn.platform.module.assets.event.message;

import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

import java.io.Serial;
import java.io.Serializable;

/**
 * 设备消息事件类，用于统一处理设备上报消息
 * @author LLD
 * @date 2024/7/17
 */
@Setter
@Getter
public class DeviceMessageEvent extends ApplicationEvent implements Serializable {
    @Serial
    private static final long serialVersionUID = -3026819725198148410L;

    public DeviceMessageEvent() {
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

    /**
     * 数据类型，目前主要用于做能源水、电、气数据上报区分
     * 对应枚举EnergyTypeConstants
     */
    private String typeCode;

    public static DeviceMessageEvent of(String messageId, MessageTypeEnum messageType, DeviceDataChangeVO payload, String typeCode){
        DeviceMessageEvent event = new DeviceMessageEvent();
        event.setMessageId(messageId);
        event.setMessageType(messageType);
        event.setPayload(payload);
        event.setTypeCode(typeCode);
        return event;
    }

}
