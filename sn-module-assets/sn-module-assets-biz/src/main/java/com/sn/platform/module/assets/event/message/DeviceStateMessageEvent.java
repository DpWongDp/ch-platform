package com.sn.platform.module.assets.event.message;

import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

import java.io.Serial;
import java.io.Serializable;

/**
 * 设备状态消息事件类，用于统一处理设备状态事件
 * @author LLD
 * @date 2024/7/17
 */
@Setter
@Getter
public class DeviceStateMessageEvent extends ApplicationEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = -3026819725198148410L;

    public DeviceStateMessageEvent() {
        super(serialVersionUID);
    }

    /**
     * 原始数据
     */
    private BaseMessage message;

    public static DeviceStateMessageEvent of(BaseMessage message){
        DeviceStateMessageEvent event = new DeviceStateMessageEvent();
        event.setMessage(message);
        return event;
    }
}
