package com.sn.platform.module.maintenance.api.repairorder.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 工单统计情况DTO
 * @author LLD
 * @date 2024/12/2
 */
@Data
public class OrderCountDTO {

    @Schema(description = "总数")
    private Integer total;

    @Schema(description = "已完成总数")
    private Integer completed;

    @Schema(description = "未完成总数")
    private Integer uncompleted;
}
