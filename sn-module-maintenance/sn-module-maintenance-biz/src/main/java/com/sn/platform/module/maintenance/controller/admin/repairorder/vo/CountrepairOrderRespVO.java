package com.sn.platform.module.maintenance.controller.admin.repairorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 报修工单趋势 Response VO")
@Data
@ToString(callSuper = true)
public class CountrepairOrderRespVO {
    @Schema(description = "时间")
    private String date;
    @Schema(description = "统计值")
    private Integer value;
}
