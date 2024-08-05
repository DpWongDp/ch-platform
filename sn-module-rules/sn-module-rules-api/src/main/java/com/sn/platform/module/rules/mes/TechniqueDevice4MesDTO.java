/**
 * Copyright 2024 bejson.com
 */
package com.sn.platform.module.rules.mes;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Auto-generated: 2024-03-25 17:0:38
 *
 * @author bejson.com (i@bejson.com)
 * @website http://www.bejson.com/java2pojo/
 */
@Setter
@Getter
public class TechniqueDevice4MesDTO {
    /**
     * deviceCode
     */
    private String deviceCode;
    /**
     * correlationDeviceName
     */
    private String correlationDeviceName;
    /**
     * deviceId
     */
    private String deviceId;
    /**
     * 设备属性列表
     */
    private List<TechniqueDeviceAttribute4MesDTO> attributeList;
    
}