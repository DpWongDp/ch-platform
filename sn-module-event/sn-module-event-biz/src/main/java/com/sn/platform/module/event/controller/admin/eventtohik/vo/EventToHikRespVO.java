package com.sn.platform.module.event.controller.admin.eventtohik.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 事件类型-海康事件编码映射 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EventToHikRespVO extends EventToHikBaseVO {

    @Schema(description = "事件编码id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7223")
    private String id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
