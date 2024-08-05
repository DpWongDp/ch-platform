package com.sn.platform.module.risk.controller.admin.assessments.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;

/**
 * @author LLD
 * @date 2023/12/27
 */
@Data
@Schema(description = "风险研判库 - 安全事故危害条形图 VO")
public class RiskAccidentCountVO implements Comparable<RiskAccidentCountVO>{

    @Schema(description = "字典名称")
    private String dictName;

    @Schema(description = "字典key")
    private String dictKey;

    @Schema(description = "风险数量")
    private Long number;

    @Schema(description = "风险数占比")
    private BigDecimal percent;

    /**
     * 用于比较大小排序
     * @param vo 比较值
     * @return 结果
     */
    @Override
    public int compareTo(@NotNull RiskAccidentCountVO vo) {
        return Long.compare(vo.number, this.number);
    }
}
