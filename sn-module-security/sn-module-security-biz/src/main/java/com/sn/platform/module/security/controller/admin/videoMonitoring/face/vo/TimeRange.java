package com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo;

import lombok.Data;

/**
 * 组布控-时间计划模板-时间段数组
 * @author ZHH
 * @date 2023/9/26
 */

@Data
public class TimeRange {

    /**
     * 开始时间，时分，如“00:00”
     */
    private String startTime;

    /**
     * 	结束时间，时分，如“00:00”
     */
    private String endTime;
}
