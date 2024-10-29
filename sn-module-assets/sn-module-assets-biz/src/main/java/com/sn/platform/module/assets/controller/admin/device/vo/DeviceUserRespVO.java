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
     * 产品ID
     */
    private String productId;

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
