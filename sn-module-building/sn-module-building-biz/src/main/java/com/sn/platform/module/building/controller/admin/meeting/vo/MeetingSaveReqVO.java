package com.sn.platform.module.building.controller.admin.meeting.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 会议室信息管理新增/修改 Request VO")
@Data
public class MeetingSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3409")
    private Long id;

    @Schema(description = "会议室名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "会议室名称不能为空")
    private String name;

    @Schema(description = "会议室类型", example = "1")
    private String type;

    @Schema(description = "会议室地点绑定", requiredMode = Schema.RequiredMode.REQUIRED, example = "26097")
    @NotEmpty(message = "会议室地点绑定不能为空")
    private String locationId;

    @Schema(description = "可容纳人数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "可容纳人数不能为空")
    private Integer capacity;

    @Schema(description = "管理部门")
    private String adminDept;

    @Schema(description = "启用状态", example = "2")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

}