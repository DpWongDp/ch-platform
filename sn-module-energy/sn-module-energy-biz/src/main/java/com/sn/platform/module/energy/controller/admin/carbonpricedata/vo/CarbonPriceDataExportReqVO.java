package com.sn.platform.module.energy.controller.admin.carbonpricedata.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳定价数据 Excel 导出 Request VO，参数和 CarbonPriceDataPageReqVO 是一致的")
@Data
public class CarbonPriceDataExportReqVO {

    @Schema(description = "交易平台Id", example = "27154")
    private Long tradingPlatformId;

    @Schema(description = "交易平台名称", example = "王五")
    private String tradingPlatformName;

    @Schema(description = "碳定价", example = "31637")
    private BigDecimal price;

    @Schema(description = "定价时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] fixPriceTime;

    @Schema(description = "启用状态,0禁用 1 启用")
    private Byte useState;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
