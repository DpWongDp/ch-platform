package com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo;

import lombok.Data;

import java.util.List;

/**
 * 组布控的时间计划模板
 * @author ZHH
 * @date 2023/9/26
 */

@Data
public class GroupDeployTimeBlock {

    /**
     * 星期几，1-7分别表示周一至周七
     */
    private String dayOfWeek;

    /**
     * 时间段数组，一天可以有多个时间段
     */
    private List<TimeRange> timeRange;
}
