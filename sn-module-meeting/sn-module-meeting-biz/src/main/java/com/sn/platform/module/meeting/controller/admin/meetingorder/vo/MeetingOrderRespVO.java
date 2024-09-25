package com.sn.platform.module.meeting.controller.admin.meetingorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "管理后台 - 会议室预约 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MeetingOrderRespVO {

    @Schema(description = "预约记录id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1096")
    @ExcelProperty("预约记录id")
    private Long id;

    @Schema(description = "会议室地点绑定", requiredMode = Schema.RequiredMode.REQUIRED, example = "26097")
    @ExcelProperty("会议室地点绑定")
    private String locationId;

    @Schema(description = "会议室id", requiredMode = Schema.RequiredMode.REQUIRED, example = "16867")
    @ExcelProperty("会议室id")
    private String meetingId;

    @Schema(description = "主题", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("主题")
    private String theme;

    @Schema(description = "人数")
    @ExcelProperty("人数")
    private Integer peopleNum;

    @Schema(description = "会议主讲人", example = "芋艿")
    @ExcelProperty("会议主讲人")
    private String hostPersonName;

    @Schema(description = "申请人", requiredMode = Schema.RequiredMode.REQUIRED, example = "25199")
    @ExcelProperty("申请人")
    private String appointmentPersonId;

    @Schema(description = "申请时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("申请时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

    @Schema(description = "通过时间")
    @ExcelProperty("通过时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date appointmentDate;

    @Schema(description = "会议开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("会议开始时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @Schema(description = "会议结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("会议结束时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    @Schema(description = "预约状态", example = "2")
    @ExcelProperty("预约状态")
    private Integer appointmentStatus;

    @Schema(description = "会议时长")
    @ExcelProperty("会议时长")
    private String meetingTime;

    @Schema(description = "会议文件逗号分隔")
    @ExcelProperty("会议文件逗号分隔")
    private String meetingFiles;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "审核人", example = "17961")
    @ExcelProperty("审核人")
    private String reviewId;

    @Schema(description = "审核时间")
    @ExcelProperty("审核时间")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    @Schema(description = "预约人手机号")
    @ExcelProperty("预约人手机号")
    private String mobile;

    @Schema(description = "参会人员id逗号分隔", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("参会人员id逗号分隔")
    private String meetingPeople;

    @Schema(description = "会议内容")
    @ExcelProperty("会议内容")
    private String meetingDetail;

}