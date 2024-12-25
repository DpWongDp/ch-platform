package com.sn.platform.module.building.controller.admin.typeconfig.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产类型信息管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TypeConfigRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "24431")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "类型code", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("类型code")
    private String typeCode;

    @Schema(description = "类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("类型名称")
    private String typeName;

    @Schema(description = "父id", example = "19520")
    @ExcelProperty("父id")
    private Long parentId;

    @Schema(description = "父名称", example = "李四")
    @ExcelProperty("父名称")
    private String parentName;

    @Schema(description = "排序")
    @ExcelProperty("排序")
    private Integer sort;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "启用状态", example = "1")
    @ExcelProperty("启用状态")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}