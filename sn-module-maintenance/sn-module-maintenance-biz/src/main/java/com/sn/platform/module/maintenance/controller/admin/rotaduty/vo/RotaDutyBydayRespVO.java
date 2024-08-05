package com.sn.platform.module.maintenance.controller.admin.rotaduty.vo;

import com.sn.platform.module.maintenance.dal.dataobject.rotaduty.RotaDutyDO;
import com.sn.platform.module.maintenance.dal.dataobject.rotatype.RotaTypeDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 值班日历 按天统计Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RotaDutyBydayRespVO extends RotaDutyBaseVO{
    @Schema(description = "班次类型管理 DO")
    private RotaTypeDO rotaTypeDO;
    @Schema(description = "值班人员List")
    private List<RotaDutyDO> list;
}
