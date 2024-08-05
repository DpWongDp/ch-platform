package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * @author LG
 */
@Schema(description = "管理后台 - 今日运行概览BIM Response VO")
@Data
@ToString(callSuper = true)
public class ProductDeviceRunBimRespVO {
    /**
     * 工作时间
     */
    @Schema(description = "工作时间")
    public Double workDate;
    /**
     * 稼动率
     */
    @Schema(description = "稼动率")
    public Double utilizationRateDate;

    @Schema(description = "今天故障时间")
    private Double faultDate;

    @Schema(description = "今日故障率")
    private Double failureRateDate;
}
