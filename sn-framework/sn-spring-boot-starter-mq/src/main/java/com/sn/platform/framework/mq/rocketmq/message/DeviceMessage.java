package com.sn.platform.framework.mq.rocketmq.message;

import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cloud.bus.event.RemoteApplicationEvent;

/**
 * 属性上报消息
 *
 * @author
 * @since 2023/11/23
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceMessage extends RemoteApplicationEvent implements BaseMessage {
    
    private String messageId;
    private String thingId;
    private MessageTypeEnum messageType;
    private String payload;
    /**
     * 产品编号
     */
    private String typeCode;
    /**
     * 第三方标识
     */
    private String deviceCode;
    /**
     * 业务类型
     */
    private String type;
//    /**
//     * 当前消息产生时间戳
//     */
//    private Long timestamp;
public DeviceMessage(Object source, String originService, String destination, String messageId, String thingId,
                    MessageTypeEnum messageType, String payload, String typeCode, String deviceCode, String type) {
    super(source, originService, destination);
    this.messageId = messageId;
    this.thingId = thingId;
    this.messageType = messageType;
    this.payload = payload;
    this.typeCode = typeCode;
    this.deviceCode = deviceCode;
    this.type = type;
}

}
