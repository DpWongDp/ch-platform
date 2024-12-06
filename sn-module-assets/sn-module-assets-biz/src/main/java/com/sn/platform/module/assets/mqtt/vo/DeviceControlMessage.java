package com.sn.platform.module.assets.mqtt.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 设备反控消息（平台->驱动）
 * @author laona
 * @since 2024/12/5
 */
@Data
public class DeviceControlMessage implements Serializable {
    @Serial
    private static final long serialVersionUID = -4942512093240568308L;
    /**
     * 消息唯一Id
     */
    private String messageId;
    /**
     * 反控标志
     */
    private String functionId;
    /**
     * 设备编号/id列表
     */
    private List<String> thingId;
    /**
     * 请求荷载
     */
    private Map<String, Object> reqPayload;
    /**
     * 时间戳(消息拼装时间，即消息发送时间)
     */
    private Long timestamp;

}
