package com.sn.platform.module.maintenance.controller.admin.repairorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 报修工单管理 Response VO")
@Data
@ToString(callSuper = true)
public class CountFinishRateRespVO {
    @Schema(description = "类型")
    private String name;
    @Schema(description = "统计值")
    private Long value;
}
