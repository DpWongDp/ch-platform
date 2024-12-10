package com.sn.platform.module.assets.api.device.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 设备反控消息（平台->驱动）
 * @author laona
 * @since 2024/12/5
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceControlRespMessageDTO implements Serializable {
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
    private String thingId;
    /**
     * 参数
     */
    List<InputDTO<String, Object>> inputs;
    /**
     * 时间戳(消息拼装时间，即消息发送时间)
     */
    private Long timestamp;

    /**
     * 回调标志位，成功 true, 失败 false
     */
    private Boolean success;

    /**
     * 回复结果
     */
    private String failReason;

    /**
     * 回复结果
     */
    private Integer failReasonCode;

    public Boolean isSuccess() {
        return !isFail();
    }

    public Boolean isFail() {
        return success == null || !success;
    }

    public static DeviceControlRespMessageDTO of() {
        return new DeviceControlRespMessageDTO();
    }
}
