package com.sn.platform.module.energy.controller.admin.warningconfig.vo;

import com.sn.platform.module.energy.dal.dataobject.warningthreshold.WarningThresholdDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 用能预警配置 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarningConfigRespVO extends WarningConfigBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1006")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "关联设备数量")
    private Long total;
    @Schema(description = "预警阈值")
    private List<WarningThresholdDO> warningThresholdDOList;
}
