package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 设备状态 VO
 * @author LLD
 * @date 2024/12/5
 */
@Data
public class DeviceStateVO {

    @Schema(description = "设备类型编码")
    private String deviceType;

    @Schema(description = "离线个数")
    private Integer total;

    @Schema(description = "总个数")
    private Integer offline;

    @Schema(description = "在线个数")
    private Integer online;

    @Schema(description = "在线率(已处理成百分比)")
    private String onlineRate;
}
