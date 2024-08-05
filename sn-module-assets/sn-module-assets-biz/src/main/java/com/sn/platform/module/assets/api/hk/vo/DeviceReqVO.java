package com.sn.platform.module.assets.api.hk.vo;

import lombok.Data;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/11/29 15:40
 */
@Data
public class DeviceReqVO {
    /**
     * 页码
     */
    private Integer pageNo;

    /**
     * 	页大小
     */
    private Integer pageSize;
    /**
     * 	页大小
     */
    private String resourceType;
    /**
     * 	父编码
     */
    private String parentIndexCode;
    /**
     * 	false当前子级 true 所有子集
     */
    private boolean isSubRegion;
}
