package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 设备统计返回 Response VO")
@Data
@ToString(callSuper = true)
public class EquipmentOperationMonitoringnRespVO {
    @Schema(description = "产品名字")
    private String productName;
    @Schema(description = "产品Code")
    private String productCode;
    @Schema(description = "数量")
    private BigDecimal value;
    @Schema(description = "总数")
    private Long total;
}
