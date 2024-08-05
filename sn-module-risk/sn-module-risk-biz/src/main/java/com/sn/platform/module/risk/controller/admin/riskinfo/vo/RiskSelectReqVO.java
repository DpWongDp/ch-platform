package com.sn.platform.module.risk.controller.admin.riskinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author LLD
 * @date 2023/12/26
 */
@Schema(description = "管理后台 - 风险清单挑选后VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RiskSelectReqVO extends RiskInfoBaseVO{

    @Schema(description = "存在多个版本数量")
    private Integer total;

    @Schema(description = "最高版本")
    private Integer maxVersion;


}
