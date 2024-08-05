package com.sn.platform.module.assets.api.driver.event.alarm;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 紧急报警事件
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
    public class EmergencyAlarmEvent {
    /**
     * 主键
     */
    private String eventId;
    /**
     * 开始时间
     */
    private String startTime;
    /**
     * 结束时间
     */
    private String endTime;
    /**
     * 事件源所属区域路径
     */
    private String regionName;
    /**
     * 事件源名称
     */
    private String srcName;
    /**
     * 事件源资源类型
     */
    private String srcType;
    /**
     * 	事件类型，327687：紧急报警
     */
    private Integer eventType;
    /**
     * 事件源indexCode
     */
    private String srcIndex;
    /**
     * 事件源所属设备id
     */
    private String srcParentIndex;
    /**
     * 事件状态，0-瞬时 1-开始 2-停止 3-事件脉冲 4-事件联动结果更新
     */
    private Integer status;



}
