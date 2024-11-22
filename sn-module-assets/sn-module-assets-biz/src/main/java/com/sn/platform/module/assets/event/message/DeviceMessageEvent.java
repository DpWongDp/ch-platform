package com.sn.platform.module.assets.event.message;

import com.sn.platform.framework.common.message.BaseMessage;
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
     * 统一消息替
     */
    private BaseMessage message;

    /**
     * 原始数据
     */
    private DeviceDataChangeVO payload;
    
    public static DeviceMessageEvent of(BaseMessage message, DeviceDataChangeVO payload) {
        DeviceMessageEvent event = new DeviceMessageEvent();
        event.setMessage(message);
        event.setPayload(payload);
        return event;
    }
    
}
