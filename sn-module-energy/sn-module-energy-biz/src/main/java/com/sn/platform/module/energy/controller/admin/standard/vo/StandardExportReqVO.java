package com.sn.platform.module.energy.controller.admin.standard.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 基准值配置 Excel 导出 Request VO，参数和 StandardPageReqVO 是一致的")
@Data
public class StandardExportReqVO {

    @Schema(description = "基准名称", example = "芋艿")
    private String standardName;

    @Schema(description = "基准值")
    private Double standardValue;

    @Schema(description = "基准单位")
    private String unit;

    @Schema(description = "启用状态", example = "2")
    private int status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @ExcelProperty("时间类型")
    private Integer timeType;

    @ExcelProperty("基准值统计对象")
    private Integer standardType;
    /**
     * 基准值类型(standard_child_type)
     */
    private Integer standardChildType;
}
