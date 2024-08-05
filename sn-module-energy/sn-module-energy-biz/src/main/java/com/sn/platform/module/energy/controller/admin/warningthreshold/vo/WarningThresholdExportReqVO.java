package com.sn.platform.module.energy.controller.admin.warningthreshold.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 预警阈值 Excel 导出 Request VO，参数和 WarningThresholdPageReqVO 是一致的")
@Data
public class WarningThresholdExportReqVO {

    @Schema(description = "预警配置id", example = "26326")
    private Long warningConfigId;

    @Schema(description = "阈值key")
    private String thresholdKey;

    @Schema(description = "阈值key对应的值")
    private BigDecimal thresholdValue;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
