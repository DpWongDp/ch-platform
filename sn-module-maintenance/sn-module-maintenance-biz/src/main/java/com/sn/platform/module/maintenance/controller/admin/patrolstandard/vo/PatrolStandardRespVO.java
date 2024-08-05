package com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo;

import com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems.PatrolStandardItemsDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 巡检标准配置 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolStandardRespVO extends PatrolStandardBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21026")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "巡检标准关联项目列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<PatrolStandardItemsDO> patrolStandardItemsDOList;
    @Schema(description = "适用设备类型名字")
    private String deviceTypeName;
    @Schema(description = "修改时间")
    private LocalDateTime updateTime;
    @Schema(description = "修改人")
    private String updater;
}
