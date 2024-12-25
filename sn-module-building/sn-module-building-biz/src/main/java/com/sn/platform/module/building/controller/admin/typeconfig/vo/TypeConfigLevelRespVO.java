package com.sn.platform.module.building.controller.admin.typeconfig.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 资产类型信息管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TypeConfigLevelRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "24431")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("类型名称")
    private String typeName;

    @Schema(description = "父id", example = "19520")
    @ExcelProperty("父id")
    private Long parentId;

}