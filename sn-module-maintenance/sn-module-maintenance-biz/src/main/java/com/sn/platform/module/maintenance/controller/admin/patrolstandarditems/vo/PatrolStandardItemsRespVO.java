package com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 维保标准关联项目表(保养,巡检) Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolStandardItemsRespVO extends PatrolStandardItemsBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "29561")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
