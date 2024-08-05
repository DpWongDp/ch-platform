package com.sn.platform.module.event.controller.admin.centerorder.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "事件管理 - 事件中心分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CenterOrderPageReqVO extends PageParam {

    @Schema(description = "事件产生时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] eventTime;

    @Schema(description = "事件类型(详见字典event_type)", example = "1")
    private String eventType;

    @Schema(description = "事件编码")
    private String eventCode;

    @Schema(description = "处理状态 0待处理 1处理中 2已处理", example = "2")
    private String status;

    @Schema(description = "发起人id", example = "4553")
    private String originId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "发起人部门id")
    private String originDeptId;
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 事件名称
     */
    private String eventName;
    /**
     * 事件级别
     */
    private Integer eventLevel;
}
