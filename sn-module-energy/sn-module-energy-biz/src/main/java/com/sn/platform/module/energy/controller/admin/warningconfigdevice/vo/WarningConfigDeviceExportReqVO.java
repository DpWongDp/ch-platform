package com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 用能预警配置设备关联 Excel 导出 Request VO，参数和 WarningConfigDevicePageReqVO 是一致的")
@Data
public class WarningConfigDeviceExportReqVO {

    @Schema(description = "预警配置id", example = "27772")
    private String warningConfigId;

    @Schema(description = "设备id", example = "31209")
    private String deviceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
