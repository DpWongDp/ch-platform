package com.sn.platform.module.rule.controller.admin.noticelevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 告警级别 Response VO")
@Data
@ExcelIgnoreUnannotated
public class NoticeLevelRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1030")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "级别排序")
    @ExcelProperty("级别排序")
    private Integer ordinal;

    @Schema(description = "告警级别名称", example = "赵六")
    @ExcelProperty("告警级别名称")
    private String name;

    @Schema(description = "推送方式(tel,sms,app,pc,数组封装)", example = "2")
    @ExcelProperty("推送方式(tel,sms,app,pc,数组封装)")
    private String publishType;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}