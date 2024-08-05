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
public class TechniqueDeviceAttribute4MesDTO implements Serializable {
    /**
     * 设备属性id
     */
    private String attributeId;
    /**
     * 属性标识符
     */
    private String attributeCode;
    /**
     * 属性名称
     */
    private String attributeName;
    /**
     * 数据类型
     */
    private String deviceDataType;
    /**
     * 单位
     */
    private String unit;
    /**
     * 属性值
     */
    private String attribute;
    
}