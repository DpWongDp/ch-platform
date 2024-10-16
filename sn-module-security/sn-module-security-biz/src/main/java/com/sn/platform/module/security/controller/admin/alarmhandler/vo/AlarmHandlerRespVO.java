package com.sn.platform.module.security.controller.admin.alarmhandler.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 告警处理人 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AlarmHandlerRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15024")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "人员Id", example = "26757")
    @ExcelProperty("人员Id")
    private Long userId;

    @Schema(description = "昵称", example = "王五")
    @ExcelProperty("昵称")
    private String nickname;

    @Schema(description = "部门ID", example = "2108")
    @ExcelProperty("部门ID")
    private Long deptId;

    @Schema(description = "部门名称", example = "王五")
    @ExcelProperty("部门名称")
    private String deptName;

    @Schema(description = "手机号码")
    @ExcelProperty("手机号码")
    private String mobile;

    @Schema(description = "备注(200字)")
    @ExcelProperty("备注(200字)")
    private String remarks;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}