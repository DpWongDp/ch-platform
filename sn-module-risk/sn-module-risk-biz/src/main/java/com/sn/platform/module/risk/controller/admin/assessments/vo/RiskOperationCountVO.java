package com.sn.platform.module.risk.controller.admin.assessments.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.jetbrains.annotations.NotNull;

/**
 * 作业场所风险数 Count VO
 * @author LLD
 * @since 2023/12/28
 */
@Schema(description = "风险研判库-作业场所风险数VO")
@Data
public class RiskOperationCountVO implements Comparable<RiskOperationCountVO>{

    @Schema(description = "范围名称")
    private String rangeName;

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

    /**
     * 用于比较大小排序
     * @param vo 比较值
     * @return 结果
     */
    @Override
    public int compareTo(@NotNull RiskOperationCountVO vo) {
        return Long.compare(vo.total, this.total);
    }
}
