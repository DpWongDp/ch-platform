package com.sn.platform.module.security.dal.dataobject.weatherstation;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;
import org.apache.ibatis.type.JdbcType;

import java.time.LocalDateTime;

/**
 * 气象站属性记录 DO
 *
 * @author 超级管理员
 */
@TableName("security_weather_station")
@KeySequence("security_weather_station_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeatherStationDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 设备编号
     */
    private String deviceCode;
    /**
     * 温度
     */
    private String temperature;
    /**
     * 湿度
     */
    private String humidity;
    /**
     * PM2.5
     */
    private String pm25;
    /**
     * PM10
     */
    private String pm10;
    /**
     * 室外风速监测
     */
    private String windSpeed;
    /**
     * 室外风力监测
     */
    private String  windMonitor;
    /**
     * 室外风向监测 0: 北风;1: 东北风;2: 东风; 3: 东南风; 4: 南风; 5: 西南风; 6: 西风; 7西北风
     */
    private String windControl;
    /**
     * 室外风向度数
     */
    private String windDirection;
    /**
     * 日照时数(0-24h,当天累计值)
     */
    private String sunlightHours;

    /**
     * 室外光照度监测
     */
    private String illumination;
    /**
     * 紫外线强度
     */
    private String uvIntensity;
    /**
     * 室外阳光辐射监测
     */
    private String sunshine;
    /**
     * 累计雨量
     */
    private String rainfallTotal;
    /**
     * 当前雨量
     */
    private String rainfallCurrent;
    /**
     * 瞬时雨量
     */
    private String rainFall;
    /**
     * 日雨量
     */
    private String rainfallDaily;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 最后更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    /**
     * 创建者，目前使用 SysUser 的 id 编号
     *
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @TableField(fill = FieldFill.INSERT, jdbcType = JdbcType.VARCHAR)
    private String creator;
    /**
     * 更新者，目前使用 SysUser 的 id 编号
     *
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @TableField(fill = FieldFill.INSERT_UPDATE, jdbcType = JdbcType.VARCHAR)
    private String updater;
    /**
     * 是否删除
     */
    @TableLogic
    private Boolean deleted;
}
