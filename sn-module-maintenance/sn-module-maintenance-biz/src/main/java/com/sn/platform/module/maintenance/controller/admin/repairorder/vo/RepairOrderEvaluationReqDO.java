package com.sn.platform.module.maintenance.controller.admin.repairorder.vo;

import com.sn.platform.module.maintenance.dal.dataobject.repairevaluation.RepairEvaluationDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 报修工单评分管理 Request VO")
@Data
@ToString(callSuper = true)
public class RepairOrderEvaluationReqDO {

    @Schema(description = "工单单号")
    private String orderId;
    @Schema(description = "bpm任务编号", example = "16995")
    private String procTaskId;
    @Schema(description = "评分信息")
    private RepairEvaluationDO repairEvaluationDO;
}
