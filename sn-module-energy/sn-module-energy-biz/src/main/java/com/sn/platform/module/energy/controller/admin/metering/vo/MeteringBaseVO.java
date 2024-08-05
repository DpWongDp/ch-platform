package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 电表,水表,气表用能 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class MeteringBaseVO {

    @Schema(description = "采集电表(水表,气表)读数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "采集电表(水表,气表)读数不能为空")
    private BigDecimal total;

    @Schema(description = "上一次采集读数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "上一次采集读数不能为空")
    private BigDecimal lastTotal;

    @Schema(description = "能源类型(1.电，2.水，3.气)", example = "1")
    private Integer type;

    @Schema(description = "采集时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "采集时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime collectionTime;

    @Schema(description = "上一次采集时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime lastCollectionTime;

    @Schema(description = "单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "21863")
    @NotNull(message = "单价不能为空")
    private BigDecimal unitPrice;

    @Schema(description = "用量")
    private BigDecimal value;

    @Schema(description = "年")
    private Integer year;

    @Schema(description = "月")
    private Integer month;

    @Schema(description = "日")
    private Integer day;

    @Schema(description = "小时")
    private Integer hour;

    @Schema(description = "分")
    private Integer minute;

    @Schema(description = "设备编码")
    private String deviceCode;

    @Schema(description = "设备Id")
    private Long deviceId;



}
