package com.sn.platform.module.energy.controller.admin.carbonpricedata.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 碳定价数据 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CarbonPriceDataBaseVO {

    @Schema(description = "交易平台Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27154")
    @NotNull(message = "交易平台Id不能为空")
    private Long tradingPlatformId;

    @Schema(description = "交易平台名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotNull(message = "交易平台名称不能为空")
    private String tradingPlatformName;

    @Schema(description = "碳定价", example = "31637")
    private BigDecimal price;

    @Schema(description = "定价时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime fixPriceTime;

    @Schema(description = "启用状态,0禁用 1 启用")
    private Byte useState;

}
