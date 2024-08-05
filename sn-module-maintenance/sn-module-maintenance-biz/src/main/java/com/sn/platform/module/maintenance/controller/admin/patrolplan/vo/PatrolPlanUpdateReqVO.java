package com.sn.platform.module.maintenance.controller.admin.patrolplan.vo;

import com.sn.platform.module.maintenance.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 巡检计划更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolPlanUpdateReqVO extends PatrolPlanBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "7634")
    @NotNull(message = "主键不能为空")
    private Long id;
    /***
     *巡检计划关联的设备
     */
    @Schema(description = "巡检计划关联的设备列表")
    private List<PatrolPlanDeviceDO> list;
}
