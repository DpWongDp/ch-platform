package com.sn.platform.module.security.api.parking.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 按车辆类型和通行类型统计车辆通行记录数
 * @date 2025/1/7
 */
@Data
@Builder
public class ParkingRecordTypeStatisticsRespDTO {

    @Schema(description = "月保车辆进场数")
    private Long monthlyCome;

    @Schema(description = "临时车辆进场数")
    private Long tempCome;

    @Schema(description = "月保车辆出场数")
    private Long monthlyGo;

    @Schema(description = "临时车辆出场数")
    private Long tempGo;

    @Schema(description = "总进场数")
    private Long totalCome;

    @Schema(description = "总出场数")
    private Long totalGo;

    @Schema(description = "总出入场数")
    private Long total;

}
