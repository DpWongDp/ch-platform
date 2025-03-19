package com.sn.platform.module.building.controller.admin.checkeventalarm.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 盘点告警信息管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CheckEventAlarmPageReqVO extends PageParam {

    @Schema(description = "任务编号")
    private String orderCode;

    @Schema(description = "任务名称", example = "芋艿")
    private String orderName;

    @Schema(description = "告警时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] alarmTime;

    @Schema(description = "盘点时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] keepWatchTime;

    @Schema(description = "告警内容")
    private String alarmContent;
    @Schema(description = "告警编号")
    private String alarmCode;

    @Schema(description = "告警工单状态", example = "1")
    private Integer status;

    @Schema(description = "资产编号")
    private String assetNumber;

    @Schema(description = "资产名称", example = "王五")
    private String assetName;

    @Schema(description = "处理人")
    private String handleUser;

    @Schema(description = "处理人电话")
    private String handlePhone;

    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    private String handleUrl;

    @Schema(description = "说明")
    private String handleRemarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}