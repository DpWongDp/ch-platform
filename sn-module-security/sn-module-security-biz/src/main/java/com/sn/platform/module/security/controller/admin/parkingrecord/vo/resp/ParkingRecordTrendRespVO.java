package com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 过车记录趋势统计 Response VO
 * @date 2024/11/20
 */
@Data
@Builder
@Schema(description = "过车记录趋势响应对象类")
public class ParkingRecordTrendRespVO {

    @Schema(description = "时间标签")
    private String dimension;

    @Schema(description = "进场数")
    private Long enter;

    @Schema(description = "出场数")
    private Long exit;

    @Schema(description = "总数")
    private Long total;

}
