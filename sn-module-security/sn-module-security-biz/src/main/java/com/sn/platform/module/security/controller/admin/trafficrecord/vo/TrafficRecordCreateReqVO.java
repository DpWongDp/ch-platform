package com.sn.platform.module.security.controller.admin.trafficrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "安全管理 - 通行记录创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrafficRecordCreateReqVO extends TrafficRecordBaseVO {
    /**
     * 事件ID，唯一标识这个事件(驱动中为eventId)
     */
    private String id;

}
