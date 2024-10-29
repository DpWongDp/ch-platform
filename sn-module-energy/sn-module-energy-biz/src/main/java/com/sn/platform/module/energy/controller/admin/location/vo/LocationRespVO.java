package com.sn.platform.module.energy.controller.admin.location.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 能源区域维度 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LocationRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4662")
    @ExcelProperty("主键")
    private String id;

    @Schema(description = "区域名称", example = "张三")
    @ExcelProperty("区域名称")
    private String name;

    @Schema(description = "排序号")
    @ExcelProperty("排序号")
    private Long sort;

    @Schema(description = "父id", example = "31429")
    @ExcelProperty("父id")
    private String parentId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}