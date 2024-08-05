package com.sn.platform.module.maintenance.controller.admin.deviceorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 生产设备工单统计 Request VO")
@Data
@ToString(callSuper = true)
public class DeviceOrderCountRespVO {
    @Schema(description = "保养总数")
    private BigDecimal patrolOrderNum;
    @Schema(description = "巡检总数")
    private BigDecimal maintenanceOrderNum;
    @Schema(description = "报修总数")
    private BigDecimal repairOrderNum;
}
