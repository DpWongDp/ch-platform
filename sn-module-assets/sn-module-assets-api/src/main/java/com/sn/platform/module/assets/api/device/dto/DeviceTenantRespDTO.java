package com.sn.platform.module.assets.api.device.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 设备信息api响应dto(包含设备的租户信息)
 * @date 2025/1/2
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceTenantRespDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = -4942512093240568308L;

    /**
     * 设备id
     */
    private String id;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备编码
     */
    private String deviceCode;

    /**
     * 第三方id
     */
    private String thirdId;

    /**
     * 设备类型
     */
    private String deviceType;

    /**
     * 物模型
     */
    private String deviceMetadata;

    /**
     * 产品id
     */
    private String productId;

    /**
     * 产品名称
     */
    private String productName;

    /**
     * 父id
     */
    private String parentId;

    /**
     * 状态(notActive:禁用,online:在线,offline:离线,fault:故障)
     */
    private String state;

    /**
     * 空间id
     */
    private String spaceId;

    /**
     * 空间名称
     */
    private String spaceName;

    /**
     * 使用状态(use:使用中,srap:报废)
     */
    private String useState;

    /**
     * 租户id
     */
    private String tenantId;

}
