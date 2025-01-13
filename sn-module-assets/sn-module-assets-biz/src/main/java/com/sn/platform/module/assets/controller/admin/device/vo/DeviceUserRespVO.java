package com.sn.platform.module.assets.controller.admin.device.vo;

import lombok.Data;

/**
 * 设备关联租户和用户信息
 * @author LLD
 * @date 2024/10/29
 */
@Data
public class DeviceUserRespVO {

    /**
     * 设备ID
     */
    private String deviceId;

    /**
     * 设备编号
     */
    private String deviceCode;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 区域Id
     */
    private String spaceId;

    /**
     * 区域名称
     */
    private String spaceName;

    /**
     * 产品ID
     */
    private String productId;

    /**
     * 产品名称
     */
    private String productName;

    /**
     * 用户ID
     */
    private String userId;
    /**
     * 昵称
     */
    private String nickname;
    /**
     * 租户 ID
     */
    private String tenantId;
}
