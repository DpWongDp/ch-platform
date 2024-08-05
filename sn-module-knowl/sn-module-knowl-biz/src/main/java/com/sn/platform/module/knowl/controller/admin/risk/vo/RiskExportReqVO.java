package com.sn.platform.module.knowl.controller.admin.risk.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 安全知识行业风险库 Excel 导出 Request VO，参数和 RiskPageReqVO 是一致的")
@Data
public class RiskExportReqVO {

    @Schema(description = "风险编号")
    private String riskCode;

    @Schema(description = "风险名称", example = "张三")
    private String riskName;

    @Schema(description = "风险类型(knowl_risk_type)", example = "1")
    private Integer riskType;

    @Schema(description = "附件Url", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
