package com.sn.platform.module.energy.controller.admin.warningconfig.vo;

import com.sn.platform.module.energy.dal.dataobject.warningthreshold.WarningThresholdDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 用能预警配置创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarningConfigCreateReqVO extends WarningConfigBaseVO {
    /**
     * 阈值对象
     */
    @Schema(description = "阈值对象")
    private List<WarningThresholdDO> thresholdList;
}
