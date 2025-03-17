package com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 巡检工单关联设备管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolOrderDevicePageReqVO extends PageParam {

    @Schema(description = "订单id", example = "3840")
    private Long orderId;
    @Schema(description = "订单Code", example = "3840")
    private String orderCode;
    @Schema(description = "工单名称", example = "3840")
    private String name;
    @Schema(description = "工单执行人", example = "3840")
    private Long userId;

    @Schema(description = "设备id", example = "12795")
    private String deviceId;

    @Schema(description = "系统参数CommonOrderDeviceStatus", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "查询时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] completeStartTime;
}
