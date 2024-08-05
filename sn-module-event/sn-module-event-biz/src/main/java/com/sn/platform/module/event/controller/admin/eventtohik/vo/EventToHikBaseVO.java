package com.sn.platform.module.event.controller.admin.eventtohik.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 事件类型-海康事件编码映射 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class EventToHikBaseVO {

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
    @NotNull(message = "是否接收（0否 1是）")
    private Integer isReceive;

    @Schema(description = "告警等级", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "告警等级不能为空")
    private Integer alarmLevel;

}
