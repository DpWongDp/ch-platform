package com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 工单关联设备填写管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplateOrderDeitemsRespVO extends TemplateOrderDeitemsBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "12750")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
