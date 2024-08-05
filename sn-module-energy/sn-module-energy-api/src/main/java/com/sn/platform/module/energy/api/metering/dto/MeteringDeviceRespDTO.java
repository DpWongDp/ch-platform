package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 工单统计管理 Response VO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MeteringDeviceRespDTO {
    private static final long serialVersionUID = -3918338637233545607L;

    /**
     * 维度
     */
    @Schema(description = "维度")
    private String dimension;
    /**
     * 维度
     */
    @Schema(description = "名称")
    private Integer name;
    /**
     * 数值
     */
    @Schema(description = "数值")

    private BigDecimal value;

    /**
     * 维度
     */
    @Schema(description = "开始时间")
    private String startTime;

    /**
     * 结束时间
     */
    @Schema(description = "结束时间")
    private String endTime;
}
