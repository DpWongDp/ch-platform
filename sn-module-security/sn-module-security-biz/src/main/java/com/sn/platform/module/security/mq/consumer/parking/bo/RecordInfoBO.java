package com.sn.platform.module.security.mq.consumer.parking.bo;

import lombok.Builder;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 过车记录上报信息BO类
 * @date 2024/11/13
 */
@Data
@Builder
public class RecordInfoBO {

    /**
     * 停车场名称
     */
    private String parkName;

    /**
     * 停车场编码
     */
    private String parkCode;

    /**
     * 车牌号
     */
    private String carNumber;

    /**
     * 车辆类型(停车类型)--暂定0:月保车辆;1:临时车辆--24.11.13
     */
    private Integer carType;

    /**
     * 进出类型(0:出;1:进)
     */
    private Integer accessType;

    /**
     * 入场时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime inTime;

    /**
     * 入场图片路径
     */
    private String inCarPhoto;

    /**
     * 入场通行位置
     */
    private String inAccessLocation;

    /**
     * 出场时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime outTime;

    /**
     * 出场图片路径
     */
    private String outCarPhoto;

    /**
     * 出场通行位置
     */
    private String outAccessLocation;

    /**
     * 租户id
     */
    private Long tenantId;

    /**
     * 入场卡口相机通道编码
     */
    private String enterItcDevChnid;

    /**
     * 出场卡口相机通道编码
     */
    private String exitItcDevChnid;

    /**
     * 相机通道名称
     */
    private String channelName;

}
