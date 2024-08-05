package com.sn.platform.module.security.controller.admin.weatherstation.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 气象站属性记录 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class WeatherStationExcelVO {

    @ExcelProperty("时间")
    private LocalDateTime createTime;
    @ExcelProperty("室外温度(℃)")
    private String temperature;

    @ExcelProperty("室外湿度(%RH)")
    private String humidity;

    @ExcelProperty("室外PM2.5(μg/m³)")
    private String pm25;

    @ExcelProperty("室外PM10监测(μg/m³)")
    private String pm10;

    @ExcelProperty("风速(m/s)")
    private String windSpeed;
    @ExcelProperty( "风力(级)")
    private String  windMonitor;
    @ExcelProperty("风向")
    private String windControl;
    @ExcelProperty("风向度数(度)")
    private String windDirection;
    @ExcelProperty( "瞬时雨量(mm/min)")
    private String rainfall;
    @ExcelProperty("光照度(lux)")
    private String illumination;
    @ExcelProperty("紫外线(级)")
    private String uvIntensity;
    @ExcelProperty("阳光辐射(w/㎡)")
    private String sunshine;
}
