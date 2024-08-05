package com.sn.platform.module.maintenance.controller.admin.templateitems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 保养标准关联工具 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplateItemsRespVO extends TemplateItemsBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "24492")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
