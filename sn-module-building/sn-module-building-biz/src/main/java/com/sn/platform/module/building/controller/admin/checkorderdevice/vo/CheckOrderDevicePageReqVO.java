package com.sn.platform.module.building.controller.admin.checkorderdevice.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产盘点设备分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CheckOrderDevicePageReqVO extends PageParam {

    @Schema(description = "计划编号", example = "13691")
    private Long orderId;
    @Schema(description = "计划名字", example = "13691")
    private String planName;

    @Schema(description = "巡更资产id", example = "10112")
    private String propertyId;
    @Schema(description = "巡更资产编号", example = "10112")
    private String propertyCode;
    @Schema(description = "开始执行时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startTime;

    @Schema(description = "结束执行时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endTime;

    @Schema(description = "状态(0:待盘,1:正常,2:盘盈,3:盘亏)", example = "2")
    private Integer status;
    @Schema(description = "状态(0:已盘)", example = "2")
    private Integer alreadyStatus;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}