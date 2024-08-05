package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 今日运行概览 Response VO")
@Data
@ToString(callSuper = true)
public class ProductDeviceRunRespVO {
    /**
     * 在线时间
     */
    @Schema(description = "在线时间")
    public BigDecimal onlineDate;
    /**
     * 在线时间同比
     */
    @Schema(description = "在线时间同比")
    public BigDecimal onlineCompare;
    /**
     * 工作时间
     */
    @Schema(description = "工作时间")
    public BigDecimal workDate;
    /**
     * 工作时间同比
     */
    @Schema(description = "工作时间同比")
    public BigDecimal workCompare;
    /**
     * 稼动率
     */
    @Schema(description = "稼动率")
    public BigDecimal utilizationRateDate;
    /**
     * 稼动率同比
     */
    @Schema(description = "稼动率同比")
    public BigDecimal utilizationRateCompare;
}
