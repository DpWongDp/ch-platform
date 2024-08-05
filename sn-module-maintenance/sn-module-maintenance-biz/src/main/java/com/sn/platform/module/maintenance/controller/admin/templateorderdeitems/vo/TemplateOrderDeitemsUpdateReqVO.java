package com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 工单关联设备填写管理更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplateOrderDeitemsUpdateReqVO extends TemplateOrderDeitemsBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "12750")
    @NotNull(message = "主键不能为空")
    private Long id;

}
