package com.sn.platform.module.assets.api.device.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * @author ZHH
 * @description 工艺工程详细计划响应类
 * @date 2024/6/13 9:49
 */
@Getter
@Setter
public class DeviceProductProjectDetailReqDTO {
    /**
     * 计划明细id
     */
    private String id;
    /**
     * 工程id
     */
    private String projectId;
    /**
     * 计划状态 枚举值有：未派工、已派工、已开始、已完成
     */
    private String status;
    /**
     * 工程编码 支持模糊
     */
    private String code;
    /**
     * 工程名称 支持模糊
     */
    private String name;
    /**
     * 经营订单编码 支持模糊
     */
    private String orderCode;
    /**
     * 经营订单名称 支持模糊
     */
    private String orderName;
    /**
     * 工序编码
     */
    private String technologyCode;
    /**
     * 页码 默认为1
     */
    private Integer pageNum;
    /**
     * 页码大小 默认为10
     */
    private Integer pageSize;

}
