package com.sn.platform.module.security.mq.consumer.parking.bo;

import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 停车场上报信息BO类
 * @date 2024/11/12
 */
@Data
public class ParkingInfoBO {
    /**
     * 停车场id
     */
    private String parkId;

    /**
     * 停车场名称
     */
    private String parkName;

    /**
     * 停车场编号
     */
    private String parkCode;

    /**
     * 总车位数
     */
    private Integer totalSpace;

    /**
     * 剩余车位数
     */
    private Integer remainSpace;

    /**
     * 总预定车位数
     */
    private Integer totalBookSpace;

    /**
     * 剩余预定车位数
     */
    private Integer remainBookSpace;

    /**
     * 停车场状态(0:正常;1:异常/已作废)
     */
    private Integer status;

    /**
     * 租户id
     */
    private Long tenantId;

    /**
     * 在场车辆数
     */
    private Integer curUsed;

}
