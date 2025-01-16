package com.sn.platform.module.rule.controller.admin.sceneaction.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 场景执行器 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SceneActionRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25838")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "场景ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "14153")
    @ExcelProperty("场景ID")
    private String sceneId;

    @Schema(description = "触发器ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27441")
    @ExcelProperty("触发器ID")
    private String triggerId;

    @Schema(description = "是否并行执行动作")
    @ExcelProperty("是否并行执行动作")
    private Integer parallel;

    @Schema(description = "执行器(alarm,device,notify)")
    @ExcelProperty("执行器(alarm,device,notify)")
    private String executor;

    @Schema(description = "告警([executor]为[alarm]时不能为空)")
    @ExcelProperty("告警([executor]为[alarm]时不能为空)")
    private String alarm;

    @Schema(description = "通知([executor]为[notify]时不能为空)")
    @ExcelProperty("通知([executor]为[notify]时不能为空)")
    private String notify;

    @Schema(description = "设备([executor]为[device]时不能为空)")
    @ExcelProperty("设备([executor]为[device]时不能为空)")
    private String device;

    @Schema(description = "拓展字段")
    @ExcelProperty("拓展字段")
    private String options;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}