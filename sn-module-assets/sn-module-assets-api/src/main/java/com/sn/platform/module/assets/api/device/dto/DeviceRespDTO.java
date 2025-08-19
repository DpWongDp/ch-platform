package com.sn.platform.module.assets.api.device.dto;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class DeviceRespDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 7234614112791950671L;
    private String id;
    private String deviceName;
    private String deviceCode;
    private String thirdId;
    private String label;
    private String devicePlace;
    private String devicePlaceId;
    private String productId;

    private String productName;
    private String spaceName;

    private String spaceId;
    private String deriveMetadata;
    /**
     * 图片地址
     */
    private String photoUrl;

    /**
     * 品牌
     */
    private String brands;

    /**
     * 型号
     */
    private String model;
    /**
     * 安装日期
     */
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime installationDate;
    /**
     * 设备类型
     */
    private String deviceType;
    /**
     * ip
     */
    private String ip;
    /**
     * 状态(notActive:禁用,online:在线,offline:离线,fault:故障)
     */
    private String state;
    /**
     * 告警状态
     */
    private String alarmState;
    /**
     * 拓展字段
     */
    private String extended;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 产品分类编码
     */
    private String categoryCode;

    /**
     * 产品分类名称
     */
    private String categoryName;
}
