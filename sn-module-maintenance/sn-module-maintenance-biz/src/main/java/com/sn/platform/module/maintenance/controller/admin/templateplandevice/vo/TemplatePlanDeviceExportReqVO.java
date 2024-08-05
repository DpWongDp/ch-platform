package com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 保养计划关联设备 Excel 导出 Request VO，参数和 TemplatePlanDevicePageReqVO 是一致的")
@Data
public class TemplatePlanDeviceExportReqVO {

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "保养计划id", example = "14757")
    private Long maintenancePlanId;

    @Schema(description = "设备id", example = "5876")
    private Long deviceId;

}
