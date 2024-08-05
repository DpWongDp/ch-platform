package com.sn.platform.module.knowl.controller.admin.risk.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 安全知识行业风险库 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class RiskBaseVO {

    @Schema(description = "风险编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "风险编号不能为空")
    private String riskCode;

    @Schema(description = "风险名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "风险名称不能为空")
    private String riskName;

    @Schema(description = "风险类型(knowl_risk_type)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "风险类型(knowl_risk_type)不能为空")
    private Integer riskType;

    @Schema(description = "附件Url", example = "https://www.iocoder.cn")
    private String fileUrl;

}
