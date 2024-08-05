package com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo;

import com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems.PatrolStandardItemsDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 巡检标准配置更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolStandardUpdateReqVO extends PatrolStandardBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21026")
    @NotNull(message = "id不能为空")
    private Long id;
    @Schema(description = "巡检标准关联项目列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<PatrolStandardItemsDO> patrolStandardItemsDOList;
}
