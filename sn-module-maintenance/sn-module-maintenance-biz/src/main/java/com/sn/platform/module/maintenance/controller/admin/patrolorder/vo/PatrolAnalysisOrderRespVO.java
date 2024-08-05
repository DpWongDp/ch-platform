package com.sn.platform.module.maintenance.controller.admin.patrolorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 巡检工单报表记录管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolAnalysisOrderRespVO extends PatrolOrderBaseVO {
    @Schema(description = "类型")
    private String name;
    /**
     * 设备总数
     */
    @Schema(description = "统计总数")
    private BigDecimal value;
}
