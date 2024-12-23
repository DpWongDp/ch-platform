package com.sn.platform.module.assets.controller.admin.device.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 输入参数 VO
 * 【暂未使用，但是可以预留扩展点】
 * @author laona
 * @since 2024/12/23
 */
@Deprecated
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceMetaServiceInputParamVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 4370020864705863108L;
    /**
     * 参数编码
     */
    private String code;
    /**
     * 参数名称
     */
    private String name;
    /**
     * 类型
     */
    private Integer type;
    /**
     * 详细参数
     */
    private String config;
    /**
     * 是否必填(1必填，0非必填)
     */
    private Integer required;

    public static DeviceMetaServiceInputParamVO of() {
        return new DeviceMetaServiceInputParamVO();
    }
}
