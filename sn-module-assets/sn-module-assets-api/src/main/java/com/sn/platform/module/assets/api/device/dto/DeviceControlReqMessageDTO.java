package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
public class DeviceControlReqMessageDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -4942512093240568308L;
    /**
     * 消息唯一Id
     */
    @Schema(description = "消息唯一Id")
    private String messageId;
    /**
     * 反控标志
     */
    @Schema(description = "反控标志")
    private String functionId;
    /**
     * 设备编号/id列表
     */
    @Schema(description = "第三方标识")
    private String thingId;
    /**
     * 参数
     */
    @Schema(description = "反控参数")
    List<InputDTO<String, Object>> payload;
    /**
     * 时间戳(消息拼装时间，即消息发送时间)
     */
    @Schema(description = "时间戳")
    private Long timestamp;

    public static DeviceControlReqMessageDTO of() {
        return new DeviceControlReqMessageDTO();
    }
}
