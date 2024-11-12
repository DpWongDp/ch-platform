package com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工单趋势 Response VO
 * @date 2024/11/9
 */
@Data
@Builder
@Schema(description = "工单趋势响应对象")
public class ParkOrderTrendRespVO {

    @Schema(description = "时间标签")
    private String dimension;

    @Schema(description = "数量")
    private Integer value;

}
