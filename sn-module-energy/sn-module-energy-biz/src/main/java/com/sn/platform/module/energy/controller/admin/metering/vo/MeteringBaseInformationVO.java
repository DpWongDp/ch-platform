package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 光伏系统-基础信息VO
 */
@Data
public class MeteringBaseInformationVO {

    @Schema(description = "类型")
    private String type;

    @Schema(description = "面积")
    private String area;

    @Schema(description = "并网时间")
    private String gridTime;

    @Schema(description = "装机容量")
    private BigDecimal installedCapacity;

    @Schema(description = "光伏板个数")
    private Integer panels;

    @Schema(description = "逆变器个数")
    private Integer inverters;

}
