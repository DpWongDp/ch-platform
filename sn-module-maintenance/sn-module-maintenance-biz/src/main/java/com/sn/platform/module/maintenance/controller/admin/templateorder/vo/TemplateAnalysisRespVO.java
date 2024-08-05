package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 维保工单记录管理 Response VO")
@Data
@ToString(callSuper = true)
public class TemplateAnalysisRespVO {

    @Schema(description = "类型")
    private String name;
    /**
     * 设备总数
     */
    @Schema(description = "统计总数")
    private BigDecimal value;
}
