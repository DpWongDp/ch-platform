package com.sn.platform.module.rule.controller.admin.scenetrigger.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 场景触发器新增/修改 Request VO")
@Data
public class SceneTriggerSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27919")
    private String id;

    @Schema(description = "场景ID", example = "32206")
    private String sceneId;

    @Schema(description = "类型名称", example = "李四")
    private String name;

    @Schema(description = "设备触发(json,[type]为[device]时不能为空)")
    private String device;

    @Schema(description = "定时器触发(json,[type]为[timer]时不能为空)")
    private String timer;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "类型(device,timer,manual)", example = "1")
    private String type;

    @Schema(description = "产品分类编码", example = "26540")
    private String categoryCode;

    @Schema(description = "产品ID", example = "26540")
    private String productId;

    @Schema(description = "手动触发(json,[type]为[manual时不能为空])")
    private String manual;

    @Schema(description = "防抖配置(n秒内只处理第一次)")
    private Long shakeLimit;

}