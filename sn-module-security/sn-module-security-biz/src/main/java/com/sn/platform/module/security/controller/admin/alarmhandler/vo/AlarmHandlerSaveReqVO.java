package com.sn.platform.module.security.controller.admin.alarmhandler.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 告警处理人新增/修改 Request VO")
@Data
public class AlarmHandlerSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15024")
    private String id;

    @Schema(description = "人员Id", example = "26757")
    private Long userId;

    @Schema(description = "昵称", example = "王五")
    private String nickname;

    @Schema(description = "部门ID", example = "2108")
    private Long deptId;

    @Schema(description = "部门名称", example = "王五")
    private String deptName;

    @Schema(description = "手机号码")
    private String mobile;

    @Schema(description = "备注(200字)")
    private String remarks;

}