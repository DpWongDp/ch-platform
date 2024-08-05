package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.intrusion;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 区域入侵事件报文
 * @author ZHH
 * @date 2023/9/23
 */

@Data
public class IntrusionEventData {

    /**
     * 数据模型标识
     */
    private String dataType;

    /**
     * 数据接收时间
     */
    private String recvTime;

    /**
     * 数据发送时间
     */
    private String sendTime;

    /**
     * 数据触发时间
     */
    private String dateTime;

    /**
     * 设备的IP地址
     */
    private String ipAddress;

    /**
     * 设备端口号
     */
    private Integer portNo;

    /**
     * 设备通道号
     */
    private Integer channelID;

    /**
     * 事件类型名称
     */
    private String eventDescription;

    /**
     * 事件类型
     */
    private String eventType;

    /**
     * 分析结果
     */
    private List<Map<String,Object>> fielddetection;
}
