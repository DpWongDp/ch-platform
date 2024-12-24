package com.sn.platform.module.assets.websocket.message;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * <h1>设备实时响应消息</h1>
 * @author laona
 * @since 2024/12/24
 */
@Data
public class DeviceReqMessage implements Serializable {
    @Serial
    private static final long serialVersionUID = -9148687055159828948L;
    /**
     * 产品 ID
     */
    private String productId;
    /**
     * 设备 ID
     */
    private String deviceId;
    /**
     * 物模型编码
     */
    private String property;
    /**
     * 平台类型(按照平台类型进行返回)
     */
    private String platformType;

    public static DeviceReqMessage of() {
        return new DeviceReqMessage();
    }
}
