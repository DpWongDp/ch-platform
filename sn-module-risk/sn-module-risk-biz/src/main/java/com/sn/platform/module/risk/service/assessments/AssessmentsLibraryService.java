package com.sn.platform.module.risk.service.assessments;

import com.sn.platform.module.risk.controller.admin.assessments.vo.*;
import com.sn.platform.module.risk.enums.RCountDateTypeEnum;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <h1>风险研判库服务接口</h1>
 * @author laona
 * @since 2023/12/18
 */
public interface AssessmentsLibraryService {

    /**
     * 隐患排查治理-隐患数
     * @param dateType {@link RCountDateTypeEnum}日期类型
     * @param dateTime 指定时间
     * @return 统计结果
     */
    VulnerabilityRecordCountRespVO getRiskVulnerabilityCountStatistic(RCountDateTypeEnum dateType,
                                                                      LocalDateTime dateTime);

    /**
     * 隐患排查治理-隐患状态统计
     * @param dateType {@link RCountDateTypeEnum}日期类型
     * @param dateTime 指定时间
     * @return 统计结果
     */
    List<CommonDimensionVO> getRiskVulnerabilityStateStatistic(RCountDateTypeEnum dateType,
                                                               LocalDateTime dateTime);

    /**
     * 隐患排查治理-隐患类型
     * @param dateType {@link RCountDateTypeEnum}日期类型
     * @param dateTime 指定时间
     * @return 统计结果
     */
    VulnerabilityRecordCountRespVO getRiskVulnerabilityTypeStatistic(RCountDateTypeEnum dateType,
                                                                     LocalDateTime dateTime);

    /**
     * 本月隐患趋势
     *
     * @param dateType {@link RCountDateTypeEnum}日期类型
     * @param dateTime 指定时间
     * @return 统计结果
     */
    VulnerabilityRecordTrendRespVO getRiskVulnerabilityTrendStatistic(RCountDateTypeEnum dateType,
                                                                      LocalDateTime dateTime);

    /**
     * 隐患发生频率
     * @param dateType {@link RCountDateTypeEnum}日期类型
     * @param dateTime 指定时间
     * @return 统计结果
     */
    VulnerabilityRecordFrequentRespVO getRiskVulnerabilityFrequentStatistic(RCountDateTypeEnum dateType,
                                                                            LocalDateTime dateTime);

    /**
     * 隐患责任部门TOP10
     * @param dateType {@link RCountDateTypeEnum}日期类型
     * @param dateTime 指定时间
     * @return 统计结果
     */
    List<VulnerabilityRecordTopRespVO> getRiskVulnerabilityTopStatistic(RCountDateTypeEnum dateType,
                                                                        LocalDateTime dateTime);

    /**
     * 部门整改效率TOP10
     * @param dateType {@link RCountDateTypeEnum}日期类型
     * @param dateTime 指定时间
     * @return 统计结果
     */
    List<VulnerabilityRecordReformTopRespVO> getRiskVulnerabilityReformTopStatistic(RCountDateTypeEnum dateType,
                                                                              LocalDateTime dateTime);

    /**
     * 风险辨识评估-本年度辨识范围及对象
     */
    RiskInfoCountRespVO getRiskInfoCountStatistic();

    /**
     * 风险辨识评估-风险等级分布
     */
    RiskInfoLevelRespVO getRiskLevelCountStatistic();

    /**
     * 风险辨识评估-安全风险因素
     */
    List<RiskFactorCountVO> getRiskFactorCountStatistic();

    /**
     * 风险辨识评估-可能导致事故或危害类型TOP10
     */
    List<RiskAccidentCountVO> getRiskAccidentTypeCountStatistic();

    /**
     * 风险辨识评估-作业场所风险数TOP10
     */
    List<RiskOperationCountVO> getRiskOperationStationCountStatistic();
    
    /**
     * BIM - 安全态势
     */
    VulnerabilityRecordTrendRespVO countVulnerabilityRecordByPastYear(RCountDateTypeEnum dateType,
                                                                      LocalDateTime dateTime);
}
