package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.hk;

import lombok.Data;

/**
 * @author ZHH
 * @date 2023/9/27
 */

@Data
public class ResourceInfo {

    /**
     * 设备型号
     */
    private String deviceType;

    /**
     * 设备唯一编码
     */
    private String deviceIndexCode;

    /**
     * 区域编码
     */
    private String regionIndexCode;

    /**
     * 采集时间
     */
    private String collectTime;

    /**
     * 区域名字
     */
    private String regionName;

    /**
     * 资源唯一编码
     */
    private String indexCode;

    /**
     * 设备名称
     */
    private String cn;

    /**
     * 码流传输协议，0：UDP，1：TCP
     */
    private String treatyType;

    /**
     * 厂商
     */
    private String manufacturer;

    /**
     * ip地址
     */
    private String ip;

    /**
     * 端口
     */
    private String port;

    /**
     * 	在线状态，0离线，1在线
     */
    private String online;
}
