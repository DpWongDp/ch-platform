package com.sn.platform.module.security.controller.admin.weatherstation.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 气象站属性记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeatherStationPageReqVO extends PageParam {

    @Schema(description = "设备编号")
    private String deviceCode;

    @Schema(description = "温度")
    private String temperature;

    @Schema(description = "湿度")
    private String humidity;

    @Schema(description = "PM2.5")
    private String pm25;

    @Schema(description = "PM10")
    private String pm10;

    @Schema(description = "室外风速监测")
    private String windSpeed;
    @Schema(description = "室外风力监测")
    private String  windMonitor;
    @Schema(description = "室外风向监测 0: 北风;1: 东北风;2: 东风; 3: 东南风; 4: 南风; 5: 西南风; 6: 西风; 7西北风")
    private String windControl;
    @Schema(description = "室外风向度数")
    private String windDirection;
    @Schema(description = "日照时数(0-24h,当天累计值)")
    private String sunlightHours;
    @Schema(description = "室外光照度监测")
    private String illumination;
    @Schema(description = "紫外线指数")
    private String uvIntensity;
    @Schema(description = "室外阳光辐射监测")
    private String sunshine;
    @Schema(description = "累计雨量")
    private String rainfallTotal;
    @Schema(description = "当前雨量")
    private String rainfallCurrent;
    @Schema(description = "瞬时雨量")
    private String rainFall;
    @Schema(description = "日雨量")
    private String rainfallDaily;


    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
