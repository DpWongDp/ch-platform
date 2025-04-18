package com.sn.platform.module.maintenance.api.repairorder.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 统计各类工单状态数 response DTO
 * @date 2025/1/8
 */
@Data
@Builder
public class CountOrderStatusReqDTO {

    @Schema(description = "租户id")
    private Long tenantId;

    @Schema(description = "类型(1:保养;2:巡检;3:报修)")
    private Integer type;

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "日期格式")
    private String dateFormat;

}
