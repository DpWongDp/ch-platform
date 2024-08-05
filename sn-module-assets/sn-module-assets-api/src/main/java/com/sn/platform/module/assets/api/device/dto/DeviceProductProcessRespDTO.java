package com.sn.platform.module.assets.api.device.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * @author ZHH
 * @description 工艺响应类
 * @date 2024/6/13 9:49
 */
@Getter
@Setter
public class DeviceProductProcessRespDTO {
    /**
     * 工序id
     */
    private String id;
    /**
     * 工序编码
     */
    private String code;
    /**
     * 工序名称
     */
    private String name;
    /**
     * 标准周期
     */
    private Integer standardPeriod;
    /**
     * 下发颗粒度
     *     CAMERA_STAND机位，
     *     PIPE_SECTION管段，
     *     PIPE_JOINT管节
     */
    private String particleSizeDistribution;
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    /**
     * 修改时间
     */
    private LocalDateTime updatedTime;

}
