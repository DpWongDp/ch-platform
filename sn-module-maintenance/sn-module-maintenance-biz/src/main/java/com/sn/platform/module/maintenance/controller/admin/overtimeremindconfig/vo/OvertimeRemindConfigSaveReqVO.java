package com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 工单超时配置新增/修改 Request VO")
@Data
public class OvertimeRemindConfigSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13641")
    private Long id;

    @Schema(description = "模块名称", example = "李四")
    private String orderName;

    @Schema(description = "状态（0：关闭，1：开启）", example = "1")
    private Integer status;

    @Schema(description = "超时提醒时间（分钟）")
    private Integer remindTime;

}