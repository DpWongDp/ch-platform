package com.sn.platform.module.energy.controller.admin.carbonneutralize.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 碳中和 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CarbonNeutralizeBaseVO {

    @Schema(description = "中和交易类型", example = "1")
    private Integer neutralizeTradingType;

    @Schema(description = "交易时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime tradingTime;

    @Schema(description = "生效时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime effectiveTime;

    @Schema(description = "交易平台Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19826")
    @NotNull(message = "交易平台Id不能为空")
    private Long tradingPlatformId;

    @Schema(description = "交易平台名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotNull(message = "交易平台名称不能为空")
    private String tradingPlatformName;

    @Schema(description = "交易编号")
    private String tradingCode;

    @Schema(description = "交易类型", example = "1")
    private Integer tradingType;

    @Schema(description = "交易方式,关联交易类型")
    private Integer tradingWay;

    @Schema(description = "交易凭证")
    private String tradingProof;

    @Schema(description = "证书编号")
    private String certificateCode;

    @Schema(description = "买家类型", example = "1")
    private Integer buyerType;

    @Schema(description = "电力类型", example = "1")
    private Integer electricityType;

    @Schema(description = "碳排因子")
    private BigDecimal carbonDivisor;

    @Schema(description = "交易碳量")
    private BigDecimal carbon;

    @Schema(description = "交易金额")
    private BigDecimal price;

    @Schema(description = "交易电量")
    private Integer electricity;

}
