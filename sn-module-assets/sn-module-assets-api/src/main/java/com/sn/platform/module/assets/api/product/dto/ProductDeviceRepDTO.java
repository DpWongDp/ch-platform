package com.sn.platform.module.assets.api.product.dto;

import com.sn.platform.framework.common.pojo.PageParam;
import lombok.Data;

/**
 * 参数 DTO
 *
 * @author ""
 */
@Data
public class ProductDeviceRepDTO extends PageParam {
    /**
     * 产品分类code
     */
    private String ProductDeviceCode;

    /**
     * 产品分类name
     */
    private String ProductDeviceName;
}
