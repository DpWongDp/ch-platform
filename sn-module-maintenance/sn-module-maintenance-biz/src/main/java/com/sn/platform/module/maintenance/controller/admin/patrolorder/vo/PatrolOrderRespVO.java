package com.sn.platform.module.maintenance.controller.admin.patrolorder.vo;

import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplan.PatrolPlanDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 巡检工单记录管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolOrderRespVO extends PatrolOrderBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31393")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    /**
     * 设备总数
     */
    @Schema(description = "设备总数")
    private Integer totalDeviceSize;

    /**
     * 已检验设备数
     */
    @Schema(description = "已检验设备数")
    private Integer checkedDeviceSize;

    /**
     * 未检验设备数
     */
    @Schema(description = "未检验设备数")
    private Integer ontCheckedDeviceSize;
    @Schema(description = "设备List")
    private List<PatrolOrderDeviceDO> patrolOrderDeviceList;
    @Schema(description = "关联的计划id")
    private PatrolPlanDO patrolPlanDO;

}
