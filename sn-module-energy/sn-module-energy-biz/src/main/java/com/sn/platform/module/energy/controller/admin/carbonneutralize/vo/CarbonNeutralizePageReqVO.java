package com.sn.platform.module.energy.controller.admin.carbonneutralize.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳中和分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonNeutralizePageReqVO extends PageParam {

    @Schema(description = "中和交易类型", example = "1")
    private Integer neutralizeTradingType;

    @Schema(description = "交易时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] tradingTime;

    @Schema(description = "生效时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] effectiveTime;

    @Schema(description = "交易平台Id", example = "19826")
    private Long tradingPlatformId;

    @Schema(description = "交易平台名称", example = "王五")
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

    @Schema(description = "交易碳量")
    private BigDecimal carbon;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
