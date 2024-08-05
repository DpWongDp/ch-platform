package com.sn.platform.module.maintenance.controller.admin.patrolplan.vo;

import com.sn.platform.module.maintenance.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 巡检计划创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolPlanCreateReqVO extends PatrolPlanBaseVO {

    /***
     *巡检计划关联的设备
     */
    private List<PatrolPlanDeviceDO> list;
}
