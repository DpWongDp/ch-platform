package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoBaseVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2023/11/27
 */
@Data
public class RiskReportReqVO extends RiskInfoBaseVO {

    @Schema(description = "风险评估id", example = "24608")
    private Long assessTaskId;

    @Schema(description = "风险评估任务id", example = "24608")
    private Long assessTaskRiskId;

    @Schema(description = "风险评估备注")
    private String taskRiskDescription;

    @Schema(description = "是否修改，0 未修改 1 已修改")
    private Integer updated;
}
