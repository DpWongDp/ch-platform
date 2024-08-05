package com.sn.platform.module.security.mq.message.bim;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 短信发送消息
 *
 * @author ""
 */
@Data
public class BimSendMessage {

    @NotNull(message = "唯一编码不能为空")
    private String indexCode;

    @NotNull(message = "状态不能为空")
    private Integer status;

    @NotNull(message = "告警级别不能为空")
    private Integer alarmLevel;

    @NotNull(message = "描述不能为空")
    private String description;

    @NotNull(message = "事件id不能为空")
    private String eventId;

    @NotNull(message = "告警时间不能为空")
    private LocalDateTime alarmTime;

}
