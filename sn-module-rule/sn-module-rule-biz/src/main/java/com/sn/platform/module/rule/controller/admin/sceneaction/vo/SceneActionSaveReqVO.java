package com.sn.platform.module.rule.controller.admin.sceneaction.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 场景执行器新增/修改 Request VO")
@Data
public class SceneActionSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25838")
    private String id;

    @Schema(description = "场景ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "14153")
    @NotEmpty(message = "场景ID不能为空")
    private String sceneId;

    @Schema(description = "触发器ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27441")
    @NotEmpty(message = "触发器ID不能为空")
    private String triggerId;

    @Schema(description = "是否并行执行动作")
    private Integer parallel;

    @Schema(description = "执行器(alarm,device,notify)")
    private String executor;

    @Schema(description = "告警([executor]为[alarm]时不能为空)")
    private String alarm;

    @Schema(description = "通知([executor]为[notify]时不能为空)")
    private String notify;

    @Schema(description = "设备([executor]为[device]时不能为空)")
    private String device;

    @Schema(description = "拓展字段")
    private String options;

    @Schema(description = "备注")
    private String remarks;

}