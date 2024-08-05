package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo;

import lombok.Data;

/**
 * @author ZHH
 * @date 2023/8/23
 */

@Data
public class PlaybackRequestVo {

    /**
     * 开始时间
     */
    private String startTime;

    /**
     * 结束时间
     */
    private String endTime;

    /**
     * 平台设备编码 (子系统设备唯一标识符)
     */
    private String deviceCode;


    /**
     * 通道编码
     */
    private String channelId;
    /**
     * 录像来源：2=设备，3=中心
     */
    private String recordSource;
    /**
     * 码流类型：0=所有码流，1=主码流， 2=辅码流，3=辅码流2
     */
    private String streamType;
    /**
     * 录像类型：0=全部录像
     */
    private String recordType;

    /**
     * 流类型：hls ，当需要获取hls流地址时使用
     */
    private String type;

    /**
     * 录像名字(不同厂家对文件的标识不同)
     */
    private String recordName;

    /**
     * 文件长度
     */
    private String fileLength;

    /**
     * 录像计划ID
     */
    private String planId;

    /**
     * 存储服务ID
     */
    private String ssId;

    /**
     * 磁盘ID
     */
    private String diskId;

    /**
     * 码流处理(StreamId)
     */
    private String streamId;

    /**
     * 是否淡忘
     */
    private String forgotten;

    /**
     * 录像文件信息
     */
    private String fileName;

    /**
     * 第三方标识
     */
    private String deviceNameEn;
    /**
     * 存储类型,0：中心存储
     * 1：设备存储
     * 默认为中心存储
     */
    private String recordLocation;
}
