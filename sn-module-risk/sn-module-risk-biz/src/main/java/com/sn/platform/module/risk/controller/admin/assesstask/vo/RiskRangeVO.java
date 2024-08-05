package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2023/11/2
 */
@Data
public class RiskRangeVO {

    @Schema(description = "风险范围id")
    private Long rangeId;

    @Schema(description = "风险范围版本")
    private Integer rangeVersion;

    @Schema(description = "发派人id")
    private Long dispatcherId;

    @Schema(description = "发派人名称")
    private String dispatcherName;
}
