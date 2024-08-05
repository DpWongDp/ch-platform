package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author lg
 */
@Data
public class DeviceProductCategoryRespVO {
    @Schema(description = "生产工艺名字")
    private String productCategory;
    @Schema(description = "在线数量")
    private Integer online;
    @Schema(description = "离线数量")
    private Integer offline;
    @Schema(description = "故障数量")
    private Integer fault;
    @Schema(description = "总数量")
    private Integer total;
}
