package com.sn.platform.module.cockpit.controller.admin.bim.vo.deviceInfo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BimDeviceInfoVO {

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备编号
     */
    private String deviceCode;

    /**
     * 位置
     */
    private String devicePlace;

    /**
     * 品牌
     */
    private String brands;

    /**
     * 型号
     */
    private String model;
}
