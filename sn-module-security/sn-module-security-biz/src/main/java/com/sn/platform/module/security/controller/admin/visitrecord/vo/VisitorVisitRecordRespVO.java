package com.sn.platform.module.security.controller.admin.visitrecord.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 访客到访记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class VisitorVisitRecordRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5240")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "预约编号")
    private String code;

    @Schema(description = "访客姓名", example = "李四")
    private String name;

    @Schema(description = "访客电话")
    private String phone;

    @Schema(description = "来访事由，详见字典(visitor_reason_type)", example = "1")
    private Integer reasonType;

    @Schema(description = "访客预约ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2378")
    @ExcelProperty("访客预约ID")
    private String appointmentId;

    @Schema(description = "通行地址")
    @ExcelProperty("通行地址")
    private String passAddress;

    @Schema(description = "通行时间")
    @ExcelProperty("通行时间")
    private LocalDateTime passTime;

    @Schema(description = "通行方式")
    private Integer type;
    /**
     * 数据来源，详见字典(visitor_source_type)
     */
    @Schema(description = "数据来源，详见字典(visitor_source_type)")
    private Integer sourceType;
}