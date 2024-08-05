package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 事件信息
 * @author ZHH
 * @date 2023/8/4
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Events {

    /**
     * 事件唯一标识
     */
    private String eventId;
    /**
     * 事件源编号。 物理设备即为资源编号
     */
    private String srcIndex;
    /**
     * 事件源类型
     */
    private String srcType;
    /**
     * 事件源名称
     */
    private String srcName;
    /**
     * 事件类型
     */
    private Integer eventType;
    /**
     * 事件状态
     */
    private Integer status;
    /**
     * 事件等级
     */
    private Integer eventLvl;
    /**
     * 脉冲超时时间
     */
    private Integer timeout;
    /**
     * 事件发生时间（设备时间）
     */
    private String happenTime;
    /**
     * 事件发生的事件源父设备编码
     */
    private String srcParentIndex;
    /**
     * 事件其它扩展信息
     */
    private Object data;

}
