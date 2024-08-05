package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2023/11/7
 */
@Data
public class AssessTaskReqVO {

    @Schema(description = "风险评估id")
    private Long assessTaskId;

    @Schema(description = "排序字段")
    private Integer indexSort;
}
