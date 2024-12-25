package com.sn.platform.module.building.controller.admin.meeting.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 会议室信息管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MeetingRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3409")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "会议室名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("会议室名称")
    private String name;

    @Schema(description = "会议室类型", example = "1")
    @ExcelProperty("会议室类型")
    private String type;

    @Schema(description = "会议室地点绑定", requiredMode = Schema.RequiredMode.REQUIRED, example = "26097")
    @ExcelProperty("会议室地点绑定")
    private String locationId;

    @Schema(description = "可容纳人数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("可容纳人数")
    private Integer capacity;

    @Schema(description = "管理部门")
    @ExcelProperty("管理部门")
    private String adminDept;

    @Schema(description = "启用状态", example = "2")
    @ExcelProperty("启用状态")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "会议室状态", example = "1")
    @ExcelProperty("会议室状态")
    private String useStatus;

}