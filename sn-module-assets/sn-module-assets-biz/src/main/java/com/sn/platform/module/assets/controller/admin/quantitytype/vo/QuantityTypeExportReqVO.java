package com.sn.platform.module.assets.controller.admin.quantitytype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 物量类型宏观 Excel 导出 Request VO，参数和 QuantityTypePageReqVO 是一致的")
@Data
public class QuantityTypeExportReqVO {

    @Schema(description = "物量编码")
    private String volume;

    @Schema(description = "物量单位")
    private String volumeUnit;

    @Schema(description = "物量类型", example = "2")
    private String volumeType;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
