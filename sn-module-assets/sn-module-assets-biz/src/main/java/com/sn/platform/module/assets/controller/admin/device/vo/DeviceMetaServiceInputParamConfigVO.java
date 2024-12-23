package com.sn.platform.module.assets.controller.admin.device.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 参数配置 VO
 *  【暂未使用，但是可以预留扩展点】
 * @author laona
 * @since 2024/12/23
 */
@Deprecated
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceMetaServiceInputParamConfigVO implements Serializable {
    /**
     * 名称
     */
    private String name;
    /**
     * 数值
     */
    private Object value;

    public static DeviceMetaServiceInputParamConfigVO of() {
        return new DeviceMetaServiceInputParamConfigVO();
    }
}
