package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 产品分类设备状态VO
 * @author LLD
 * @date 2024/12/5
 */
@Data
public class ProductTypeDeviceVO {

    @Schema(description = "离线设备数量")
    private Integer offline;

    @Schema(description = "停止设备数量")
    private Integer stop;

    @Schema(description = "故障报警设备数量")
    private Integer alarm;

    @Schema(description = "在线设备数量")
    private Integer online;

    @Schema(description = "运行设备数量")
    private Integer run;
}
