package com.sn.platform.module.assets.api.device.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * @author ZHH
 * @description 设备详情属性展示类
 * @date 2024/6/13 9:49
 */
@Getter
@Setter
public class DeviceAttributeListRespDTO {
    /**
     * 设备属性id
     */
    private String attributeId;
    /**
     * 设备属性编号
     */
    private String attributeCode;
    /**
     * 设备属性名称
     */
    private String attributeName;
    /**
     * 设备属性类型，枚举值，分别有:int、long、float、double、boolean、text、date、enum
     */
    private String deviceDataType;
    /**
     * 设备属性单位
     */
    private String unit;
    /**
     * 设备属性值
     */
    private Object attribute;

}
