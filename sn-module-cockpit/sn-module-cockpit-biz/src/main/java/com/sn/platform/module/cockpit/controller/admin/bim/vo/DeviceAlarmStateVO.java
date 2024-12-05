package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 设备告警状态VO
 * @author LLD
 * @date 2024/12/5
 */
@Data
public class DeviceAlarmStateVO {

    @Schema(description = "离线设备数量")
    private Integer offline;

    @Schema(description = "所有设备总数")
    private Integer total;

    @Schema(description = "已停止设备数量")
    private Integer stop;

    @Schema(description = "警报设备数量")
    private Integer alarm;

    @Schema(description = "在线设备数量")
    private Integer online;

    @Schema(description = "运行中设备数量")
    private Integer run;
}
