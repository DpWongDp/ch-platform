package com.sn.platform.module.risk.controller.admin.form.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Set;

@Schema(description = "管理后台 - 风险-检查更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FormInfoUpdateReqVO extends FormInfoBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24013")
    @NotNull(message = "主键ID不能为空")
    private Long id;


    @Schema(description = "项目ID列表(逗号分割)", example = "123,12312,123123")
    private Set<Long> projectIds;
}
