package com.sn.platform.module.meeting.controller.admin.meeting.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 会议室概览 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MeetingOverviewRespVO {

    @Schema(description = "已预约")
    private Integer booked;

    @Schema(description = "会议中")
    private Integer during;

    @Schema(description = "空闲中")
    private Integer idle;

    @Schema(description = "总数")
    private Integer total;


}