package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 驾驶舱-光伏系统-基础信息VO
 */
@Data
public class MeteringOverviewBaseInformationVO {

    @Schema(description = "光伏板个数")
    private Integer gfbNumber;

    @Schema(description = "逆变器个数")
    private Integer nbqNumber;

    @Schema(description = "装机容量")
    private BigDecimal installedCapacity;

    @Schema(description = "发电量")
    private BigDecimal total;

    @Schema(description = "收益")
    private BigDecimal income;

    @Schema(description = "发电时长")
    private BigDecimal electHour;

}
