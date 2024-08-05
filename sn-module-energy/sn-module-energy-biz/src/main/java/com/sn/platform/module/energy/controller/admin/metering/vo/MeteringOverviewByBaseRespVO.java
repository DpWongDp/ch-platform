package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author gxwc
 */
@Schema(description = "管理后台 - 设备告警管理 Response VO")
@Data
@Builder
@ToString(callSuper = true)
public class MeteringOverviewByBaseRespVO {

    @Schema(description = "类型")
    private Integer type;

    @Schema(description = "单位面积能耗值")
    private BigDecimal unitArea;

    @Schema(description = "人均面积能耗值")
    private BigDecimal perCapital;

    @Schema(description = "基数值列表")
    private List<StandardDO> standardList;

}
