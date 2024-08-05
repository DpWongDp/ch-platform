package com.sn.platform.module.maintenance.controller.admin.rotaduty.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 值班管理 Excel 导出 Request VO，参数和 RotaDutyPageReqVO 是一致的")
@Data
public class RotaDutyExportReqVO {

    @Schema(description = "值班人员id")
    private Long dutyUser;

    @Schema(description = "值班类型id", example = "18610")
    private String typeId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] dutyTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
