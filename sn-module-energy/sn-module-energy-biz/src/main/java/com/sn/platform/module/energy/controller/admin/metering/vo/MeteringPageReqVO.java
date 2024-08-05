package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 电表,水表,气表用能分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MeteringPageReqVO extends PageParam {

    @Schema(description = "采集电表(水表,气表)读数")
    private BigDecimal total;

    @Schema(description = "上一次采集读数")
    private BigDecimal lastTotal;

    @Schema(description = "能源类型(1.电，2.水，3.气)", example = "1")
    private Integer type;

    @Schema(description = "采集时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] collectionTime;

    @Schema(description = "上一次采集时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] lastCollectionTime;

    @Schema(description = "单价", example = "21863")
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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
