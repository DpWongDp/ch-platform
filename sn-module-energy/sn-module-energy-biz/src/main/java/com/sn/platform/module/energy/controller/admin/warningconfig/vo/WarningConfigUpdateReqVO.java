package com.sn.platform.module.energy.controller.admin.warningconfig.vo;

import com.sn.platform.module.energy.dal.dataobject.warningthreshold.WarningThresholdDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 用能预警配置更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarningConfigUpdateReqVO extends WarningConfigBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1006")
    @NotNull(message = "主键不能为空")
    private Long id;
    /**
     * 阈值对象
     */
    @Schema(description = "阈值对象")
    private List<WarningThresholdDO> thresholdList;

}
