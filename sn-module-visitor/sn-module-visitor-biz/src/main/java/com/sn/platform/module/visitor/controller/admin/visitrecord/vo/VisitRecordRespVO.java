package com.sn.platform.module.visitor.controller.admin.visitrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 访客到访记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class VisitRecordRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5240")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "访客预约ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2378")
    @ExcelProperty("访客预约ID")
    private String appointmentId;

    @Schema(description = "通行地址")
    @ExcelProperty("通行地址")
    private String passAddress;

    @Schema(description = "通行时间")
    @ExcelProperty("通行时间")
    private LocalDateTime passTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}