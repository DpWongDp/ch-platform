package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 事件参数信息
 * @author ZHH
 * @date 2023/8/4
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Params {

    /**
     * 事件从接收者（程序处理后）发出的时间
     * ISO8601，示例：2018-08-15T 15:53:47.000+08:00
     */
    private String sendTime;
    /**
     * 事件类别
     */
    private String ability;
    /**
     * 事件信息
     */
    private List<Events> events;
}
