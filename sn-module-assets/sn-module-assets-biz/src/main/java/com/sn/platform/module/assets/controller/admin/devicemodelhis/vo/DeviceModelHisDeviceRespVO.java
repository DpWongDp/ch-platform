package com.sn.platform.module.assets.controller.admin.devicemodelhis.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author
 */

@Schema(description = "管理后台 - 设备历史管理 Response VO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceModelHisDeviceRespVO {
    private static final long serialVersionUID = -3918338637233545607L;

    @Schema(description = "维度")
    private String dimension;

    @Schema(description = "核心数值")
    private BigDecimal value;

    @Schema(description = "运行数值")
    private BigDecimal runValue;

    @Schema(description = "失败数值")
    private BigDecimal failureValue;

    @Schema(description = "默认数值")
    private BigDecimal standbyValue;

    public static DeviceModelHisDeviceRespVO of(){
        return new DeviceModelHisDeviceRespVO()
                .setDimension("")
                .setValue(BigDecimal.ZERO)
                .setRunValue(BigDecimal.ZERO)
                .setFailureValue(BigDecimal.ZERO)
                .setStandbyValue(BigDecimal.ZERO);
    }

}
