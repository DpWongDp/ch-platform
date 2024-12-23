package com.sn.platform.module.assets.api.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 返回值  DTO
 *
 * @author ""
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class ProductDeviceRespDTO {

    /**
     * 产品或者设备id
     */
    private String productOrDeviceId;
    /**
     * 产品或者设备 code
     */
    private String ProductDeviceCode;
    /**
     * 产品或者设备名字
     */
    private String productOrDeviceName;
    /**
     * 类型(1.产品，2.设备)，可见详细类型 CategoryTypeConstants
     */
    private Integer type;
}
