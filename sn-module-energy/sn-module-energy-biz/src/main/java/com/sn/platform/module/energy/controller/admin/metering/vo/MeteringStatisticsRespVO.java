package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 生产设备能耗分析管理 Response VO")
@Data
@ToString(callSuper = true)
public class MeteringStatisticsRespVO {
    /**
     * 时间类型
     */
    private String type;
    /**
     * 今天用电量
     */
    private BigDecimal total;
    /**
     * 昨天用电量
     */
    private BigDecimal yesterTotal;
}
