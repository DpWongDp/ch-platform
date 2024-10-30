package com.sn.platform.module.energy.controller.admin.location.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Schema(description = "管理后台 - 能源区域维度 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LocationRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("主键")
    private String id;

    @Schema(description = "区域名称")
    @ExcelProperty("区域名称")
    private String name;

    @Schema(description = "排序号")
    @ExcelProperty("排序号")
    private Long sort;

    @Schema(description = "父id")
    @ExcelProperty("父id")
    private String parentId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    
    @Schema(description = "二级区域")
    private List<LocationRespVO> children;
    
    public void setChildren() {
        this.children = new ArrayList<>();
    }
}