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

    @Schema(description = "类型名称", example = "李四")
    @ExcelProperty("类型名称")
    private String name;

    @Schema(description = "设备触发(json,[type]为[device]时不能为空)")
    @ExcelProperty("设备触发(json,[type]为[device]时不能为空)")
    private String device;

    @Schema(description = "定时器触发(json,[type]为[timer]时不能为空)")
    @ExcelProperty("定时器触发(json,[type]为[timer]时不能为空)")
    private String timer;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "类型(device,timer,manual)", example = "1")
    @ExcelProperty("类型(device,timer,manual)")
    private String type;

    @Schema(description = "产品分类编码", example = "26540")
    private String categoryCode;

    @Schema(description = "产品ID", example = "26540")
    @ExcelProperty("产品ID")
    private String productId;

    @Schema(description = "手动触发(json,[type]为[manual时不能为空])")
    @ExcelProperty("手动触发(json,[type]为[manual时不能为空])")
    private String manual;

    @Schema(description = "防抖配置(n秒内只处理第一次)")
    @ExcelProperty("防抖配置(n秒内只处理第一次)")
    private Long shakeLimit;

}