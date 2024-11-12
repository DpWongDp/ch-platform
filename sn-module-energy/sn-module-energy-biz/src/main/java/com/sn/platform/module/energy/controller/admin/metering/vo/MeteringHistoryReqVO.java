package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.sn.platform.framework.es.enums.EnergyTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <h1>水电气表历史读数 VO</h1>
 *
 * @author laona
 * @since 2024-11-11
 */
@Data
public class MeteringHistoryReqVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 6166802484196749818L;
    
    @Schema(description = "开始时间")
    @NotNull
    private LocalDateTime startTime;
    
    @Schema(description = "结束时间")
    @NotNull
    private LocalDateTime endTime;
    
    @NotNull(message = "设备编码不能为空")
    @Schema(description = "设备编码")
    private String deviceCode;
    
    @NotNull
    @Schema(description = "当前页码", exampleClasses = EnergyTypeEnum.class, example = "电electric，水water，气gas")
    private String energyType;
    
    @NotNull
    @Min(value = 1, message = "最小值 1")
    @Max(value = 100, message = "最大值 1000")
    @Schema(description = "当前页码")
    private Integer pageNum;
    
    @NotNull
    @Min(value = 1, message = "最小值 1")
    @Max(value = 9999, message = "最大值 9999")
    @Schema(description = "每页数量")
    private Integer pageSize;
    
}
