package com.sn.platform.module.building.controller.admin.meetingorder.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "管理后台 - 会议室预约新增/修改 Request VO")
@Data
public class MeetingOrderSaveReqVO {

    @Schema(description = "预约记录id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1096")
    private Long id;

    @Schema(description = "会议室id", requiredMode = Schema.RequiredMode.REQUIRED, example = "16867")
    @NotEmpty(message = "会议室id不能为空")
    private String meetingId;

    @Schema(description = "主题", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "主题不能为空")
    private String theme;

    @Schema(description = "人数")
    private Integer peopleNum;

    @Schema(description = "会议主讲人", example = "芋艿")
    private String hostPersonName;

    @Schema(description = "申请人", requiredMode = Schema.RequiredMode.REQUIRED, example = "25199")
    @NotEmpty(message = "申请人不能为空")
    private String appointmentPersonId;

    @Schema(description = "申请时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "申请时间不能为空")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

    @Schema(description = "通过时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date appointmentDate;

    @Schema(description = "会议开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "会议开始时间不能为空")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @Schema(description = "会议结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @NotNull(message = "会议结束时间不能为空")
    private Date endTime;

    @Schema(description = "预约状态", example = "2")
    private Integer appointmentStatus;

    @Schema(description = "会议时长")
    private String meetingTime;

    @Schema(description = "会议文件逗号分隔")
    private String meetingFiles;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "审核人", example = "17961")
    private String reviewId;

    @Schema(description = "审核时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    @Schema(description = "预约人手机号")
    private String mobile;

    @Schema(description = "参会人员id逗号分隔", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "参会人员id逗号分隔不能为空")
    private String meetingPeople;

    @Schema(description = "会议内容")
    private String meetingDetail;

}