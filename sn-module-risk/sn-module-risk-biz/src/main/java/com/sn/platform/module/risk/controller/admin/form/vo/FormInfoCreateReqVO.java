package com.sn.platform.module.risk.controller.admin.form.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Set;

@Schema(description = "管理后台 - 风险-检查创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FormInfoCreateReqVO extends FormInfoBaseVO {

    @NotEmpty(message = "项目ID列表不能为空")
    @Schema(description = "项目ID列表(逗号分割)", example = "[123,12312,123123]")
    private Set<Long> projectIds;
}
