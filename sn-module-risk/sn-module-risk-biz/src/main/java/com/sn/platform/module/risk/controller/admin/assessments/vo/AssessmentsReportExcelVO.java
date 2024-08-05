package com.sn.platform.module.risk.controller.admin.assessments.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 风险研判库报告 Excel VO
 *
 * @author 生产安全
 */
@Data
public class AssessmentsReportExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("隐患排查治理-隐患数")
    private String vulnerabilityCount;

    @ExcelProperty("隐患排查治理-隐患状态统计")
    private String vulnerabilityState;

    @ExcelProperty("隐患排查治理-隐患类型")
    private String vulnerabilityType;

    @ExcelProperty("隐患排查治理-本月隐患趋势")
    private String vulnerabilityTrend;

    @ExcelProperty("隐患排查治理-隐患发生频率")
    private String vulnerabilityFrequent;

    @ExcelProperty("隐患排查治理-隐患责任部门TOP10")
    private String vulnerabilityTop;

    @ExcelProperty("隐患排查治理-部门整改效率TOP10")
    private String vulnerabilityReformTop;

    @ExcelProperty("风险辨识评估-本年度辨识范围及对象")
    private String riskInfoCount;

    @ExcelProperty("风险辨识评估-风险等级分布")
    private String riskLevelCount;

    @ExcelProperty("风险辨识评估-安全风险因素")
    private String riskFactorCount;

    @ExcelProperty("风险辨识评估-可能导致事故或未改类型TOP10")
    private String riskAccidentTypeCount;

    @ExcelProperty("风险辨识评估-可能导致事故或未改类型TOP10")
    private String riskOperationStationCount;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    
    
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

}
