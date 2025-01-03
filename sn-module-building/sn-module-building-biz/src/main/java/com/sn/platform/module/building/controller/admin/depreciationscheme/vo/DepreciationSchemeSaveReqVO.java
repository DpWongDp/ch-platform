package com.sn.platform.module.building.controller.admin.depreciationscheme.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 资产折旧方案新增/修改 Request VO")
@Data
public class DepreciationSchemeSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11350")
    private String id;

    @Schema(description = "方案名称", example = "赵六")
    private String name;

    @Schema(description = "首次折旧时间(0采购登记当月，1采购登记次月)")
    private Integer firstTimeDepreciation;

    @Schema(description = "折旧率(百分数值，默认0)")
    private BigDecimal rate;

    @Schema(description = "使用品率(使用逗号分割)")
    private String category;

    @Schema(description = "是否启用")
    private Integer enabled;

}