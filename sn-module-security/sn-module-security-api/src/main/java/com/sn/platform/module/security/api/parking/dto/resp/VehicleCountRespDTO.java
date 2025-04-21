package com.sn.platform.module.security.api.parking.dto.resp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 车辆通行统计响应DTO
 * 包括今日、本月和本年通行车辆数及其环比变化
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleCountRespDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 今日通行车辆数
     */
    private Integer todayCount;

    /**
     * 今日环比（与昨天相比），保留 1 位小数
     */
    private Double todayPercentageChange;

    /**
     * 本月通行车辆数
     */
    private Integer monthCount;

    /**
     * 本月环比（与上个月相比），保留 1 位小数
     */
    private Double monthPercentageChange;

    /**
     * 本年通行车辆数
     */
    private Integer yearCount;

    /**
     * 本年环比（与去年同期相比），保留 1 位小数
     */
    private Double yearPercentageChange;
}
