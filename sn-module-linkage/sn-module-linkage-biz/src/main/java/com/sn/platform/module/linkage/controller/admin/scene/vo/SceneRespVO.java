package com.sn.platform.module.linkage.controller.admin.scene.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 场景联动 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SceneRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1049")
    @ExcelProperty("id")
    private String id;

    @Schema(description = "告警名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("告警名称")
    private String name;

    @Schema(description = "触发器类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("触发器类型")
    private String triggerType;

    @Schema(description = "触发器")
    @ExcelProperty("触发器")
    private String trigger;

    @Schema(description = "触发条件")
    @ExcelProperty("触发条件")
    private String terms;

    @Schema(description = "是否并行执行动作")
    @ExcelProperty("是否并行执行动作")
    private Integer parallel;

    @Schema(description = "执行动作")
    @ExcelProperty("执行动作")
    private String actions;

    @Schema(description = "动作分支")
    @ExcelProperty("动作分支")
    private String branches;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("状态")
    private String state;

    @Schema(description = "扩展配置")
    @ExcelProperty("扩展配置")
    private String options;

    @Schema(description = "说明")
    @ExcelProperty("说明")
    private String remarks;

    @Schema(description = "启动时间")
    @ExcelProperty("启动时间")
    private LocalDateTime startTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}