/**
 * Copyright 2024 bejson.com
 */
package com.sn.platform.module.rules.mes;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * Auto-generated: 2024-03-25 17:0:38
 *
 * @author bejson.com (i@bejson.com)
 * @website http://www.bejson.com/java2pojo/
 */
@Setter
@Getter
public class TechniqueDeviceVolume4MesDTO implements Serializable {
    /**
     * 物量名称
     */
    private String volume;
    /**
     * 物量单位
     */
    private String volumeUnit;
    /**
     * 物量类型
     */
    private String volumeType;
    /**
     * 完成量/反馈量
     */
    private String feedbackVolumeTypeValue;
    /**
     * 剩余量
     */
    private String leftVolumeTypeValue;
    /**
     * 计划量
     */
    private String planVolumeTypeValue;
    
}