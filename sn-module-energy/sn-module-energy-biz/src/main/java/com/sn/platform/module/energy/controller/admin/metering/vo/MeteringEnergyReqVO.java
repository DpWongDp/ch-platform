package com.sn.platform.module.energy.controller.admin.metering.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 能源流向  Resp VO
 *
 * @author 广西文船
 */
@Data
public class MeteringEnergyReqVO {
    /**
     * 开始时间
     */
   private LocalDateTime startTime;
    /**
     * 结束时间
     */
    private LocalDateTime endTime;
    /**
     * 类型
     */
    private Integer type;
    /**
     * 设备code
     */
    private String deviceCode;
    /**
     * 设备id
     */
    private Integer deviceId;
    /**
     * 类型
     */
    private Integer relationType;
    /**
     * 设备code列表
     */
    private List<String> deviceCodeList;
    /**
     * 开始时间
     */
    private String startStringTime;
    /**
     * 结束时间
     */
    private String endStringTime;
    /**
     * 区域id
     */
    private Integer localId;
}
