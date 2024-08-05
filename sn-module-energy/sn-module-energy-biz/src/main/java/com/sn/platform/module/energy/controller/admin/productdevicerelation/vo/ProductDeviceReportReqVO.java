package com.sn.platform.module.energy.controller.admin.productdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author laona
 * @since 2024-05-21
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class ProductDeviceReportReqVO implements Serializable {
    
    @Schema(description = "产品分类编码")
    private String code;
    
    @Schema(description = "产品分类名称")
    private String name;
    
    @Schema(description = "分类类型(1产品, 2设备)")
    private Integer categoryType;
    /**
     * 能源类型：1电， 2水， 3气
     */
    @Schema(description = "设备类型(1电表，2水表,3.气表)")
    private Integer energyType;
    
    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;
    
    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;
    
    @Schema(description = "时间间隔(1h,1d,1M,1y)")
    private String interval;
}
