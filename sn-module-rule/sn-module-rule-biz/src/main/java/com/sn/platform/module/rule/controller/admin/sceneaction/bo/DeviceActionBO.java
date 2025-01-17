package com.sn.platform.module.rule.controller.admin.sceneaction.bo;

import com.sn.platform.framework.common.core.KeyValue;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author laona
 * @since 2025/1/17
 */
@Data
public class DeviceActionBO implements Serializable {
    @Serial
    private static final long serialVersionUID = -8399280565856451330L;
    /**
     * 执行器类型，device\notify\alarm
     */
    private String executor;

    private String productId;
    /**
     * 消息
     * <pre>{@code
     *             {
     *                 "functionId": "test-function-id",
     *                 "thingId": "test-third-id",
     *                 "payload": [
     *                     {
     *                         "key": "streamType",
     *                         "value": 1
     *                     },
     *                     {
     *                         "key": "protocol",
     *                         "value": "rtsp"
     *                     }
     *                 ]
     *             }
     * }</pre>
     */
    private Map<String, Object> message;

    @Data
    static class Message implements Serializable {
        private String functionId;
        private String thingId;
        private List<KeyValue<String, Object>> payload;
    }
}
