package com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo;

import lombok.Data;

/**
 * 查询抓拍事件结果集
 * @author ZHH
 * @date 2023/10/14
 */

@Data
public class CaptureEventData {

    /**
     * 事件时间 ISO8601标准
     */
    private String eventTime;
    /**
     * 性别
     * male-男，female-女
     */
    private String gender;
    /**
     * 年龄段
     */
    private String age;
    /**
     * 指定查询是否戴眼镜， yes 是， no 否
     */
    private String glass;
    /**
     * 监控点唯一标识
     */
    private String cameraIndexcode;
    /**
     * 监控点名称
     */
    private String cameraName;
    /**
     * 抓拍背景图
     */
    private String bkgUrl;
    /**
     * 抓拍小图
     */
    private String snapUrl;
}
