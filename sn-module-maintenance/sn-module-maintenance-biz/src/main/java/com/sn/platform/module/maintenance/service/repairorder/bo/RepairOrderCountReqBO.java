package com.sn.platform.module.maintenance.service.repairorder.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 报修工单统计类接口 request BO
 * @date 2025/1/9
 */
@Data
@Builder
public class RepairOrderCountReqBO {

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "统计的状态标志")
    private String status;

}
