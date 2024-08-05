package com.sn.platform.module.energy.controller.admin.unitprice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 能源单价配置 Excel 导出 Request VO，参数和 UnitPricePageReqVO 是一致的")
@Data
public class UnitPriceExportReqVO {

    @Schema(description = "能源名称", example = "芋艿")
    private String name;

    @Schema(description = "单价", example = "24199")
    private String unitPrice;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "能源类型", example = "2")
    private Integer energyType;

    @Schema(description = "单价单位")
    private String unitPriceUnit;

    @Schema(description = "有效开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startDate;

    @Schema(description = "有效结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endDate;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    
    @Schema(description = "是否启用")
    private Boolean enabled;
    
    @Schema(description = "备注(200字)", example = "随便")
    private String remark;
}
