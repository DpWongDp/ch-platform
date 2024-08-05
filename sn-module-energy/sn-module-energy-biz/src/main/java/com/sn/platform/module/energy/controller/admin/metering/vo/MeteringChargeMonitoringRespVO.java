package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 充电桩系统-充电桩-设备监测响应VO
 */
@Data
public class MeteringChargeMonitoringRespVO {

    private Long id;
    @Schema(description = "设备编码")
    private String deviceName;
    @Schema(description = "设备Code")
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
    @Schema(description = "设备状态（online在线、offline离线、fault故障）")
    private String state;

    @Schema(description = "累计充电时长(kw.h)")
    private BigDecimal totalHour;

    @Schema(description = "累计充电量(kw.h)")
    private BigDecimal chargeTotal;

    @Schema(description = "累计空闲时长(h)")
    private BigDecimal fareTotal;

    @Schema(description = "累计收益(元)")
    private BigDecimal totalInCome;

}
