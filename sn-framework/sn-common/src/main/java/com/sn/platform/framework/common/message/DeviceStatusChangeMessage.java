package com.sn.platform.framework.common.message;

import lombok.Data;
import java.io.Serializable;

@Data
public class DeviceStatusChangeMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设备客户端ID
     */
    private String clientId;

    /**
     * 设备状态 (online/offline)
     */
    private String status;

    /**
     * 事件发生时间戳（MQTT事件原始时间）
     */
    private Long eventTimestamp;

    /**
     * 消息创建时间
     */
    private Long createTime;
}
