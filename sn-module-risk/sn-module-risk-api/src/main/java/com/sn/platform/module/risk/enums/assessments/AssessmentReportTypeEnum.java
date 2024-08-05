package com.sn.platform.module.risk.enums.assessments;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>风险研判库-报表类型枚举类</h1>
 * @author laona
 * @since 2023/12/26
 */
@Getter
@AllArgsConstructor
public enum AssessmentReportTypeEnum {
    /**
     * 隐患排查治理-隐患数
     */
    VULNERABILITY_COUNT("vulnerability_count"),
    /**
     * 隐患排查治理-隐患状态统计
     */
    VULNERABILITY_STATE("vulnerability_state"),
    /**
     * 隐患排查治理-隐患类型
     */
    VULNERABILITY_TYPE("vulnerability_type"),
    /**
     * 隐患排查治理-本月隐患趋势
     */
    VULNERABILITY_TREND("vulnerability_trend"),
    /**
     * 隐患排查治理-隐患发生频率
     */
    VULNERABILITY_FREQUENT("vulnerability_frequent"),
    /**
     * 隐患排查治理-隐患责任部门TOP10
     */
    VULNERABILITY_TOP("vulnerability_top"),
    /**
     * 隐患排查治理-部门整改效率TOP10
     */
    VULNERABILITY_REFORM_TOP("vulnerability_reform_top"),
    /**
     * 风险辨识评估-本年度辨识范围及对象
     */
    RISK_INFO_COUNT("risk_info_count"),
    /**
     * 风险辨识评估-安全风险因素
     */
    RISK_FACTOR_COUNT("risk_factor_count"),
    /**
     * 风险辨识评估-风险等级分布
     */
    RISK_LEVEL_COUNT("risk_level_count"),
    /**
     * 风险辨识评估-可能导致事故或未改类型TOP10
     */
    RISK_ACCIDENT_TYPE_COUNT("risk_accident_type_count"),
    /**
     * 风险辨识评估-可能导致事故或未改类型TOP10
     */
    RISK_OPERATION_STATION_COUNT("risk_operation_station_count"),

    ;

    private final String name;

    @Override
    public String toString() {
        return getName();
    }
}
