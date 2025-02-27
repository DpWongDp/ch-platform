package com.sn.platform.module.security.api.alarm.message;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;

/**
 * <h1>设备状态消息</h1>
 * @author laona
 * @since 2025/2/27
 */
@Data
public class DeviceStateMessage implements Serializable {
    @Serial
    private static final long serialVersionUID = 9198504268667628692L;
    /**
     * 设备ID
     */
    String deviceId;
    /**
     * 设备名称
     */
    String deviceName;
    /**
     * 设备编码
     */
    String deviceCode;
    /**
     * 产品ID
     */
    String deviceProductId;
    /**
     * 产品名称
     */
    String deviceProductName;
    /**
     * 安装位置id
     */
    String deviceSpaceId;
    /**
     * 安装位置名称
     */
    String deviceSpace;
    /**
     * 告警名称
     */
    String alarmName;
    /**
     * 租户ID(必填)
     */
    @NotNull
    Long tenantId;
    /**
     * 消息类型
     */
    private MessageType messageType;

    public static DeviceStateMessage of() {
        return new DeviceStateMessage();
    }

    @Getter
    @AllArgsConstructor
    public enum MessageType {
        /**
         * 告警
         */
        alarm,
        /**
         * 消警
         */
        cancel
        ;

        public String getId() {
            return name();
        }
    }
}
