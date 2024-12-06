package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 能源趋势统计 VO
 * @author LLD
 * @date 2024/12/5
 */
@Data
public class EnergyTendencyVO {

    @Schema(description = "水/电能耗总数")
    private String total;

    @Schema(description = "总用水/电成本")
    private String cost;

    @Schema(description = "今年水/电总量（单位千瓦时，立方米）")
    private String currentYear;

    @Schema(description = "今月水/电总量（单位千瓦时，立方米）")
    private String currentMonth;

    @Schema(description = "去年水/电总量（单位千瓦时，立方米）")
    private String lastYear;

    @Schema(description = "上月水/电总量（单位千瓦时，立方米）")
    private String lastMonth;

    @Schema(description = "同比去年水/电（已处理成百分比）")
    private String totalY2y;

    @Schema(description = "同比上月水/电（已处理成百分比）")
    private String totalM2m;

    @Schema(description = "同比去年水/电成本（已处理成百分比）")
    private String costY2y;
}
