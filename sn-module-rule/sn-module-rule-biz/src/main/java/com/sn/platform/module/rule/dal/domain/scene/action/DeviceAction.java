package com.sn.platform.module.rule.dal.domain.scene.action;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
@Data
public class DeviceAction implements Serializable {
    @Serial
    private static final long serialVersionUID = 6862628462687192039L;

    @Schema(description = "数据ID")
    private String actionId;

    @Schema(description = "产品ID")
    private String productId;

    /**
     * 设备反控消息
     * <pre>{@code {
     *      "functionId": "test-function-id",
     *      "thingId": "test-device-code[或者三方标识]",
     *      "actionId": "test-action-id",
     *      "payload": [
     *          {
     *              "key": "streamType",
     *              "value": 1
     *          },
     *          {
     *              "key": "protocol",
     *              "value": "rtsp"
     *          }
     *      ]
     *  }}</pre>
     */
    @Schema(description = "设备指令")
    private List<Map<String, Object>> message;
}
