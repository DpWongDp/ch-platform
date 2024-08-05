package com.sn.platform.module.assets.api.device.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * @author ZHH
 * @description 物量列表展示类
 * @date 2024/6/13 9:49
 */
@Getter
@Setter
public class DeviceVolumeRespDTO {
    /**
     * 物量编码
     */
    private String volume;
    /**
     * 物量单位
     */
    private String volumeUnit;
    /**
     * 物量类型
     */
    private String volumeType;
    /**
     * 反馈物量值
     */
    private String feedbackVolumeTypeValue;
    /**
     * 剩余物量值
     */
    private String leftVolumeTypeValue;
    /**
     * 计划物量值
     */
    private String planVolumeTypeValue;
    /**
     * 是否是主物量， true/flase
     */
    private boolean mainVolumeFlag;
}
