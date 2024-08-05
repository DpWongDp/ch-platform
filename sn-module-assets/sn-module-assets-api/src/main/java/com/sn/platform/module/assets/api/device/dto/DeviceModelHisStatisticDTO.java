package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author ZHH
 * @description 设备运行历史Dto
 * @date 2024/5/13 13:45
 */
@Data
public class DeviceModelHisStatisticDTO implements Serializable {

    @Schema(description = "今天运行时长")
    private Integer runDate;

    @Schema(description = "今天工作时长")
    private Integer workDate;

    @Schema(description = "今天故障时长")
    private Integer faultDate;

    @Schema(description = "今日稼动率")
    private BigDecimal utilizationRateDate;

    @Schema(description = "今日故障率")
    private BigDecimal failureRateDate;

    @Schema(description = "主升码率")
    private BigDecimal mainUpRate;

}
