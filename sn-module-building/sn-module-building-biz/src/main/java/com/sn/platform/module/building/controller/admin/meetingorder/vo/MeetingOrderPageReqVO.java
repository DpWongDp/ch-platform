package com.sn.platform.module.building.controller.admin.meetingorder.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 会议室预约分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MeetingOrderPageReqVO extends PageParam {

    @Schema(description = "会议室id", example = "16867")
    private String meetingId;

    @Schema(description = "主题")
    private String theme;

    @Schema(description = "人数")
    private Integer peopleNum;

    @Schema(description = "会议主讲人", example = "芋艿")
    private String hostPersonName;

    @Schema(description = "申请人", example = "25199")
    private String appointmentPersonId;

    @Schema(description = "申请时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] applyTime;

    @Schema(description = "通过时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] appointmentDate;

    @Schema(description = "会议开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] startTime;

    @Schema(description = "会议结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] endTime;

    @Schema(description = "预约状态", example = "2")
    private Integer appointmentStatus;

    @Schema(description = "会议时长")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] meetingTime;

    @Schema(description = "会议文件逗号分隔")
    private String meetingFiles;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "审核人", example = "17961")
    private String reviewId;

    @Schema(description = "审核时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] reviewTime;

    @Schema(description = "预约人手机号")
    private String mobile;

    @Schema(description = "参会人员id逗号分隔")
    private String meetingPeople;

    @Schema(description = "会议内容")
    private String meetingDetail;

}