package com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 巡检工单关联设备管理 Excel 导出 Request VO，参数和 PatrolOrderDevicePageReqVO 是一致的")
@Data
public class PatrolOrderDeviceExportReqVO {

    @Schema(description = "订单id", example = "3840")
    private Long orderId;

    @Schema(description = "设备id", example = "12795")
    private Long deviceId;

    @Schema(description = "系统参数CommonOrderDeviceStatus", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
