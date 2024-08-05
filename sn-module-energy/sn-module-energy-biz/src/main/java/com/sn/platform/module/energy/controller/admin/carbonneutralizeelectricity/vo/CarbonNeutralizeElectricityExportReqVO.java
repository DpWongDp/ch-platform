package com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳中和-充电/光伏 Excel 导出 Request VO，参数和 CarbonNeutralizeElectricityPageReqVO 是一致的")
@Data
public class CarbonNeutralizeElectricityExportReqVO {

    @Schema(description = "中和交易类型", example = "2")
    private Integer neutralizeTradingType;

    @Schema(description = "统计时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] countTime;

    @Schema(description = "发/充电量")
    private BigDecimal electricityNum;

    @Schema(description = "等效发电时长")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private BigDecimal[] electricityTime;

    @Schema(description = "碳减排量")
    private BigDecimal carbonNum;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
