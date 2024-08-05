package com.sn.platform.module.event.api.event.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

@Schema(description = "事件管理 - 平台事件海康事件编码O")
@Data
@ToString(callSuper = true)
public class EventCodeHikRespDTO {

    @Schema(description = "平台编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "平台编码不能为空")
    private String code;

    @Schema(description = "海康编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "海康编码不能为空")
    private String hikCode;

    @Schema(description = "描述", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "描述不能为空")
    private String description;

    @Schema(description = "装换类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "装换类型不能为空")
    private Integer changeType;

    @Schema(description = "细化告警类别", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "细化告警类别不能为空")
    private Integer alarmType;

    @Schema(description = "宏观告警类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "宏观告警类型不能为空")
    private Integer orderType;

    @Schema(description = "处理状态 0停用 1启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "处理状态 0停用 1启用不能为空")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "是否接收（0否 1是）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Integer isReceive;

}
