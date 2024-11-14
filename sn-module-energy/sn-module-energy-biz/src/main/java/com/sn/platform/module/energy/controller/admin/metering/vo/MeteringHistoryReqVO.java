package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.sn.platform.framework.es.enums.EnergyTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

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
    
    @NotNull(message = "startTime不能为空")
    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;
    
    @NotNull(message = "endTime不能为空")
    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;
    
    @NotNull(message = "设备编码不能为空")
    @Schema(description = "设备编码")
    private String deviceCode;
    
    @NotNull(message = "energyType不能为空")
    @Schema(description = "能源类型", exampleClasses = EnergyTypeEnum.class, examples = {"electric", "water", "gas"})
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
