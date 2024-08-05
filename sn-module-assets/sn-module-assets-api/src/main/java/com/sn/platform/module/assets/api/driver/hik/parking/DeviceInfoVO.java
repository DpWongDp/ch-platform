package com.sn.platform.module.assets.api.driver.hik.parking;

import lombok.Data;

/**
 * @author LLD
 * @date 2023/5/19
 */
@Data
public class DeviceInfoVO {

    /**
     * 设备Id
     */
    private Integer IdRtDevice;

    /**
     * 标志信息
     */
    private Integer Flag;

    /**
     * 设备类型
     */
    private Integer Type;

    /**
     * 配置信息更新码
     */
    private Integer CfgSn;

    /**
     * 地址
     */
    private Integer Address;

    /**
     * 连接状态
     */
    private Boolean LinkCut;

    /**
     * 主机名
     */
    private String HostName;

    /**
     * 设备序列号
     */
    private String SerialNo;

    /**
     * 自定义设备描述
     */
    private String DefDesc;

    /**
     * 原始设备描述
     */
    private String OriDesc;

    /**
     * 设备通信密钥
     */
    private String ComKey;

    /**
     * IP地址
     */
    private String IpAddr;

    /**
     * 设备安装位置
     */
    private String Location;

    /**
     * 开始时间
     */
    private String StartTime;

    /**
     * 结束时间
     */
    private String StopTime;

    /**
     * 用户名
     */
    private String LoginName;

    /**
     * 密码
     */
    private String LoginPwd;

    /**
     * 预留字符串字段
     */
    private String ExStr1;

    /**
     * 预留字符串字段
     */
    private String ExStr2;

    /**
     * 设备类型
     */
    private Integer DevType;

    /**
     * 区域Id
     */
    private Integer IdRtGroup;

    /**
     * 原始设备描述
     */
    private Integer HigWarnLevel;

    /**
     * 原始设备描述
     */
    private String Content;

}