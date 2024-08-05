package com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 安全检查记录关系更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectRecordProjectBindUpdateReqVO extends InspectRecordProjectBindBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7078")
    @NotNull(message = "主键ID不能为空")
    private Long id;

}
