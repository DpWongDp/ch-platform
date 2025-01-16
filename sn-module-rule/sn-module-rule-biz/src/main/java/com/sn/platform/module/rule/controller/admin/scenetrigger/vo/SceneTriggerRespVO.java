package com.sn.platform.module.rule.controller.admin.scenetrigger.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 场景触发器 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SceneTriggerRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27919")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "场景ID", example = "32206")
    @ExcelProperty("场景ID")
    private String sceneId;

    @Schema(description = "类型(device,timer,manul)", example = "1")
    @ExcelProperty("类型(device,timer,manul)")
    private String type;

    @Schema(description = "类型名称", example = "李四")
    @ExcelProperty("类型名称")
    private String name;

    @Schema(description = "设备触发(json,[type]为[device]时不能为空)")
    @ExcelProperty("设备触发(json,[type]为[device]时不能为空)")
    private String device;

    @Schema(description = "定时器触发(json,[type]为[timer]时不能为空)")
    @ExcelProperty("定时器触发(json,[type]为[timer]时不能为空)")
    private String timer;

    @Schema(description = "手动触发(json,[type]为[manual时不能为空])")
    @ExcelProperty("手动触发(json,[type]为[manual时不能为空])")
    private String manual;

    @Schema(description = "防抖配置(json)")
    @ExcelProperty("防抖配置(json)")
    private String shakeLimit;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}