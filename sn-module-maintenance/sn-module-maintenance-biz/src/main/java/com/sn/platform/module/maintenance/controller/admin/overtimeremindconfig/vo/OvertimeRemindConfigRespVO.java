package com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 工单超时配置 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OvertimeRemindConfigRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13641")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "模块名称", example = "李四")
    @ExcelProperty("模块名称")
    private String orderName;

    @Schema(description = "状态（0：关闭，1：开启）", example = "1")
    @ExcelProperty("状态（0：关闭，1：开启）")
    private Integer status;

    @Schema(description = "超时提醒时间（分钟）")
    @ExcelProperty("超时提醒时间（分钟）")
    private Integer remindTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}