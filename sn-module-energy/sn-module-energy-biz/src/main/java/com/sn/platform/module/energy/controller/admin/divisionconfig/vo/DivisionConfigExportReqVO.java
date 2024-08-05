package com.sn.platform.module.energy.controller.admin.divisionconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产值录入管理 Excel 导出 Request VO，参数和 DivisionConfigPageReqVO 是一致的")
@Data
public class DivisionConfigExportReqVO {

    @Schema(description = "产值")
    private Double divisionValue;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "统计时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] statisticsTime;

    @Schema(description = "区域id", example = "299")
    private Long spaceId;

    @Schema(description = "启用状态(0禁用，1启动)", example = "1")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
