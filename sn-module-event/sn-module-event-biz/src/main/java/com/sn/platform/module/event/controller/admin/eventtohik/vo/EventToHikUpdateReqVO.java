package com.sn.platform.module.event.controller.admin.eventtohik.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 事件类型-海康事件编码映射更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EventToHikUpdateReqVO extends EventToHikBaseVO {

    @Schema(description = "事件编码id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7223")
    @NotNull(message = "事件编码id不能为空")
    private String id;

}
