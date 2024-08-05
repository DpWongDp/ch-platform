package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoBaseVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 查看风险评估清单列表
 * @author LLD
 * @date 2023/11/22
 */
@Data
public class RiskInfoListVO extends RiskInfoBaseVO {

    @Schema(description = "风险评估任务Id")
    private Long assessTaskRiskId;

    @Schema(description = "是否修改，0 未修改 1 已修改")
    private Integer updated;

    @Schema(description = "是否为基础数据，0 否 1 是")
    private Integer basics;

    @Schema(description = "风险评估备注")
    private String taskRiskDescription;
}
