package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 设备状态统计DTO
 * @date 2025/1/15
 */
@Data
@Builder
public class DeviceStatusCountRespDTO {

    @Schema(description = "设备总数")
    private Long sum;

    @Schema(description = "设备在线数")
    private Long online;

    @Schema(description = "设备离线数")
    private Long offline;

    @Schema(description = "各产品分类下的设备状态数统计")
    private List<CategoryData> statistics;

    @Data
    public static class CategoryData{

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

}
