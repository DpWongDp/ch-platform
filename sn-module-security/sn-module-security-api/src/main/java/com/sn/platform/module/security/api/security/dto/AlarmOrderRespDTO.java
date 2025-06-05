package com.sn.platform.module.security.api.security.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlarmOrderRespDTO {

    /**
     * id
     */
    private String id;

    /**
     * 工单名称
     */
    private String name;
    /**
     * 工单编号
     */
    private String code;
    /**
     * 工单内容
     */
    private String content;
    /**
     * 处理人ID
     */
    private String handlerId;
    /**
     * 处理人名称
     */
    private String handlerName;
    /**
     * 流程实例ID
     */
    private String instanceId;
    /**
     * 工单状态，详见字典(security_alarm_order_state)
     */
    private Integer state;
    /**
     * 是否解决，0 未解决 1已解决
     */
    private Integer solve;

    /**
     * 工单创建时间
     */
    private LocalDateTime createTime;

    /**
     * 租户ID
     */
    private String tenantId;
}
