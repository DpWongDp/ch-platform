package com.sn.platform.module.building.controller.admin.labelconfig.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产标签管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LabelConfigRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3278")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "标签名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("标签名称")
    private String labelName;

    @Schema(description = "标签类型(0:二维码,1:条形码)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("标签类型(0:二维码,1:条形码)")
    private Long labelType;

    @Schema(description = "显示字段", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("显示字段")
    private String labelFields;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}