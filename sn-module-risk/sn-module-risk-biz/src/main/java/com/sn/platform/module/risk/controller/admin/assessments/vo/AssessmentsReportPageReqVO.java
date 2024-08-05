package com.sn.platform.module.risk.controller.admin.assessments.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 风险研判库报告分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessmentsReportPageReqVO extends PageParam {

    @Schema(description = "名称", example = "王五")
    private String name;

    @Schema(description = "隐患排查治理-隐患数", example = "18329")
    private String vulnerabilityCount;

    @Schema(description = "隐患排查治理-隐患状态统计")
    private String vulnerabilityState;

    @Schema(description = "隐患排查治理-隐患类型", example = "1")
    private String vulnerabilityType;

    @Schema(description = "隐患排查治理-本月隐患趋势")
    private String vulnerabilityTrend;

    @Schema(description = "隐患排查治理-隐患发生频率")
    private String vulnerabilityFrequent;

    @Schema(description = "隐患排查治理-隐患责任部门TOP10")
    private String vulnerabilityTop;

    @Schema(description = "隐患排查治理-部门整改效率TOP10")
    private String vulnerabilityReformTop;

    @Schema(description = "风险辨识评估-本年度辨识范围及对象", example = "21579")
    private String riskInfoCount;

    @Schema(description = "风险辨识评估-风险等级分布", example = "16401")
    private String riskLevelCount;

    @Schema(description = "风险辨识评估-安全风险因素", example = "11268")
    private String riskFactorCount;

    @Schema(description = "风险辨识评估-可能导致事故或未改类型TOP10", example = "4038")
    private String riskAccidentTypeCount;

    @Schema(description = "风险辨识评估-可能导致事故或未改类型TOP10", example = "29811")
    private String riskOperationStationCount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    
    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] updateTime;
    

}
