package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * <h1>区域用能报表请求 VO </h1>
 *
 * @author laona
 * @since 2024-05-20
 */
@Schema(description = "管理后台 - 区域用能报表请求 DTO")
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class LocationDeviceReportReqDTO implements Serializable {
    /**
     * 能源类型：1电， 2水， 3气
     */
    @Schema(description = "设备类型(1电表，2水表,3.气表)")
    @NotNull(message = "能源类型[type]不能为空")
    private Integer type;
    
    @Schema(description = "区域ID")
    @NotNull(message = "区域ID[locationId]不能为空")
    private List<String> locationIdList;
    
    @Schema(description = "区域名称")
    private List<String> locationNameList;
    
    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;
    
    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;
    
    @Schema(description = "时间间隔(1h,1d,1M,1y)")
    private String interval;
    
    public static LocationDeviceReportReqDTO of() {
        return new LocationDeviceReportReqDTO();
    }
}
