package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * <h1>分项用能报表请求 VO</h1>
 * @author laona
 * @since 2024-05-31
 */
@Schema(description = "管理后台 - 分项用能报表请求 VO")
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class SubitemDeviceReportReqVO implements Serializable {
    
    @Schema(description = "分项用能ID")
    private Long id;
    
    @Schema(description = "分项用能编码")
    private String code;
    
    @Schema(description = "分项用能名称")
    private String name;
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
    
    public static SubitemDeviceReportReqVO ofDefaultVO() {
        return new SubitemDeviceReportReqVO();
    }
}
