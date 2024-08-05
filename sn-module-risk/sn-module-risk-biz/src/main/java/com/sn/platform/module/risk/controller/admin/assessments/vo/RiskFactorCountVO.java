package com.sn.platform.module.risk.controller.admin.assessments.vo;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2023/12/27
 */
@Data
@Schema(description = "风险研判库 - 安全风险因素柱形图 VO")
public class RiskFactorCountVO {

    @Schema(description = "字典名称")
    private String dictName;

    @Schema(description = "字典key")
    private String dictKey;

    @Schema(description = "统计后数量")
    private Long number;

    public static RiskFactorCountVO defaultRiskFactorCountVO() {
        RiskFactorCountVO result = new RiskFactorCountVO();
        result.setDictKey(StrUtil.EMPTY);
        result.setDictName(StrUtil.EMPTY);
        result.setNumber(0L);
        return result;
    }
}
