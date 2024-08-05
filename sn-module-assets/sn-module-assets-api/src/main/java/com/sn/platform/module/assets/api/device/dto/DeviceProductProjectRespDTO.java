package com.sn.platform.module.assets.api.device.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * @author ZHH
 * @description 工艺工程响应类
 * @date 2024/6/13 9:49
 */
@Getter
@Setter
public class DeviceProductProjectRespDTO {
    /**
     * 工程id
     */
    private String id;
    /**
     * 工程编码
     */
    private String code;
    /**
     * 工程名称
     */
    private String name;
    /**
     * 工程种类id
     */
    private String modelCategoryId;
    /**
     * 工程种类名称
     */
    private String modelCategoryName;
    /**
     * 经营订单编号
     */
    private String orderCode;
    /**
     * 经营订单名称
     */
    private String orderName;
    /**
     * 创建时间
     */
    private Date createdTime;
    /**
     * 修改时间
     */
    private Date updatedTime;
    /**
     * 合同数量
     */
    private Long contractQuantity;
    /**
     * 开工时间
     */
    private Date startTime;
    /**
     * 完成时间
     */
    private Date completeTime;
    /**
     * 业主单位
     */
    private String ownerUnit;
    /**
     * 经营订单id
     */
    private String orderId;
}
