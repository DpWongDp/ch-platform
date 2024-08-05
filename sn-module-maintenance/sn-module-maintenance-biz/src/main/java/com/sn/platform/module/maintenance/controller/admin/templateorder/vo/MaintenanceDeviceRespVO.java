package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 工单统计管理 Response VO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MaintenanceDeviceRespVO implements Serializable {
    private static final long serialVersionUID = -3918338637233545607L;

    /**
     * 维度
     */
    @Schema(description = "维度")
    private String dimension;
    /**
     * 数值
     */
    @Schema(description = "数值")

    private BigDecimal value;
}