package com.sn.platform.module.risk.controller.admin.assessments.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 风险等级统计 Resp VO
 * @author laona
 * @since 2023/12/26
 */
@Schema(description = "风险研判库-风险等级统计VO")
@Data
public class RiskInfoLevelRespVO {

    @Schema(description = "风险等级总数")
    private Long total;

    @Schema(description = "一级风险总数")
    private Long oneLevelTotal;

    @Schema(description = "二级风险总数")
    private Long twoLevelTotal;

    @Schema(description = "三级风险总数")
    private Long threeLevelTotal;

    @Schema(description = "四级风险总数")
    private Long fourLevelTotal;

    @Schema(description = "五级风险总数")
    private Long fiveLevelTotal;
}
