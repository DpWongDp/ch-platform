package com.sn.platform.module.linkage.controller.admin.scene.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 场景联动新增/修改 Request VO")
@Data
public class SceneSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1049")
    private String id;

    @Schema(description = "告警名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "告警名称不能为空")
    private String name;

    @Schema(description = "触发器类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "触发器类型不能为空")
    private String triggerType;

    @Schema(description = "触发器")
    private String trigger;

    @Schema(description = "触发条件")
    private String terms;

    @Schema(description = "是否并行执行动作")
    private Integer parallel;

    @Schema(description = "执行动作")
    private String actions;

    @Schema(description = "动作分支")
    private String branches;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "状态不能为空")
    private String state;

    @Schema(description = "扩展配置")
    private String options;

    @Schema(description = "说明")
    private String remarks;

    @Schema(description = "启动时间")
    private LocalDateTime startTime;

}