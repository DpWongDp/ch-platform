package com.sn.platform.module.assets.event.message;

import com.sn.platform.framework.es.enums.EnergyTypeEnum;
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
     * 消息类型(标记上报消息类型)
     */
    private String messageType;
    
    /**
     * 仪表类型(除了能源仪表外，其他都是 other)
     */
    private EnergyTypeEnum meterType;

    /**
     * 原始数据
     */
    private DeviceDataChangeVO payload;
    
    public static DeviceMessageEvent of(
            String messageId,
            EnergyTypeEnum meterType,
            DeviceDataChangeVO payload,
            String messageType
    ) {
        DeviceMessageEvent event = DeviceMessageEvent.of(messageId, messageType, payload);
        event.setMeterType(meterType);
        return event;
    }
    
    public static DeviceMessageEvent of(String messageId, String messageType, DeviceDataChangeVO payload) {
        DeviceMessageEvent event = new DeviceMessageEvent();
        event.setMessageId(messageId);
        event.setMessageType(messageType);
        event.setPayload(payload);
        return event;
    }
    
}
