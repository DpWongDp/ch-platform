package com.sn.platform.module.assets.service.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备状态统计DTO类
 * @date 2024/10/31
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "设备状态统计DTO类")
public class DeviceStatisticsResultDTO {

    @Schema(description = "产品分类编码")
    private String categoryCode;

    @Schema(description = "产品分类名称")
    private String categoryName;

    @Schema(description = "在线数")
    private Integer online;

    @Schema(description = "离线数")
    private Integer offline;

    @Schema(description = "总数")
    private Integer total;

}
