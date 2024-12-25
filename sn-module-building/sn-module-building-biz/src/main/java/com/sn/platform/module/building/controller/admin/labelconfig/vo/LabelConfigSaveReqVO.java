package com.sn.platform.module.building.controller.admin.labelconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 资产标签管理新增/修改 Request VO")
@Data
public class LabelConfigSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3278")
    private Long id;

    @Schema(description = "标签名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "标签名称不能为空")
    private String labelName;

    @Schema(description = "标签类型(0:二维码,1:条形码)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "标签类型(0:二维码,1:条形码)不能为空")
    private Long labelType;

    @Schema(description = "显示字段", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "显示字段不能为空")
    private String labelFields;

    @Schema(description = "备注")
    private String remarks;

}