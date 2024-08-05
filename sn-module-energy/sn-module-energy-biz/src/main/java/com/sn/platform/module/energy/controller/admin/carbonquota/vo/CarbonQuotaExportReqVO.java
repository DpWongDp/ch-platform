package com.sn.platform.module.energy.controller.admin.carbonquota.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳配额 Excel 导出 Request VO，参数和 CarbonQuotaPageReqVO 是一致的")
@Data
public class CarbonQuotaExportReqVO {

    @Schema(description = "统计年份")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] countTime;

    @Schema(description = "碳配额")
    private BigDecimal carbon;

    @Schema(description = "分配单位名称", example = "李四")
    private String unitName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
