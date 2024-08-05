package com.sn.platform.module.risk.controller.admin.inspectplanjob.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 检查计划定时任务 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class InspectPlanJobBaseVO {

    @Schema(description = "计划ID", example = "22001")
    private Long planId;

    @Schema(description = "计划对象(json)")
    private String conf;

    @Schema(description = "是否已经生成计划")
    private Integer state;

}
