package com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 工单关联设备管理 Excel 导出 Request VO，参数和 TemplateOrderDevicePageReqVO 是一致的")
@Data
public class TemplateOrderDeviceExportReqVO {

    @Schema(description = "订单id", example = "8043")
    private String orderId;

    @Schema(description = "设备id", example = "18848")
    private String deviceId;

    @Schema(description = "系统参数CommonOrderDeviceStatus", example = "2")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
