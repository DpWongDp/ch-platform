package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳排放管理 Excel 导出 Request VO，参数和 CarbonLetOutPageReqVO 是一致的")
@Data
public class CarbonLetOutExportReqVO {

    @Schema(description = "统计时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] countTime;

    @Schema(description = "设备类型", example = "2")
    private Integer deviceType;

    @Schema(description = "能源类型", example = "2")
    private Integer energyType;

    @Schema(description = "范围类型", example = "1")
    private Integer radiusType;

    @Schema(description = "排放类型", example = "1")
    private Integer letOutType;

}
