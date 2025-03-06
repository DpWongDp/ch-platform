package com.sn.platform.module.assets.websocket.message;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * <h1>设备实时请求消息</h1>
 * @author laona
 * @since 2024/12/24
 */
@Data
public class DeviceRespMessage implements Serializable {
    @Serial
    private static final long serialVersionUID = 3256634909456077429L;
    /**
     * 产品 ID
     */
    private String productId;
    /**
     * 设备 ID
     */
    private String deviceId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 三方 id
     */
    private String thirdId;
    /**
     * 物模型编码
     */
    private String property;
    /**
     * 数值
     */
    private Object value;
    /**
     * 格式化数值
     */
    private String formatValue;
    /**
     * 平台类型(按照平台类型进行返回)
     */
    private String platformType;
    /**
     * 时间戳
     */
    private Long timestamp;

    public static DeviceRespMessage of() {
        return new DeviceRespMessage();
    }
}
