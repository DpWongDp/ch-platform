package com.sn.platform.module.assets.api.device.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * @author laona
 * @since 2024-05-20
 */
@Getter
@Setter
public class DeviceProductInfoDTO {
    /**
     * 主键
     */
    private Long id;
    /**
     * 产品编码
     */
    private String productCode;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 设备类型
     */
    private String deviceType;
    /**
     * 物模型
     */
    private String metadata;
    /**
     * 所属品类ID
     */
    private String classifiedId;
    /**
     * 所属品类名称
     */
    private String classifiedName;
    /**
     * 图片地址
     */
    private String photoUrl;
    /**
     * 状态(0:禁用,1:启用)
     */
    private Boolean state;
    /**
     * 网关子设备父产品id
     */
    private Long parentId;
}
