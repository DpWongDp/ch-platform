package com.sn.platform.module.assets.api.driver.event.alarm;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 消防监测数据
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlarmFireEvent {
    /**
     * 通用资源编码
     */
    private String indexCode;
    /**
     * 设备或者传感器真实编号
     */
    private String resourceIndexCode;
    /**
     * 设备或者传感器名称
     */
    private String name;
    /**
     * 资源类型，1代表传感器，2代表设备
     */
    private Integer resourceType;
    /**
     * 传感器或者设备具体类型
     */
    private Integer type;
    /**
     * 更新时间，ISO8601格式
     */
    private String updateTime;
    /**
     * 监测数据集
     */
    private List<Monitor> values;
}
