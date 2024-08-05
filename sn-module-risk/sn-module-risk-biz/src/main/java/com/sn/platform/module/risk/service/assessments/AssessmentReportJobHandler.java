package com.sn.platform.module.risk.service.assessments;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.risk.controller.admin.assessments.vo.RiskAccidentCountVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.RiskFactorCountVO;
import com.sn.platform.module.risk.dal.dataobject.assmessments.AssessmentsReportDO;
import com.sn.platform.module.risk.enums.RCountDateTypeEnum;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * <h1>研判报告定时任务处理器</h1>
 * @author laona
 * @since 2023/12/27
 */
@Slf4j
@Component
public class AssessmentReportJobHandler {

    private final AssessmentsLibraryService libraryService;
    private final AssessmentsReportService reportService;

    public AssessmentReportJobHandler(AssessmentsLibraryService libraryService,
                                      AssessmentsReportService reportService) {
        this.libraryService = libraryService;
        this.reportService = reportService;
    }

    @XxlJob(value = "assessmentReportJobHandler")
    public void assessmentReportJobHandler() {
        List<AssessmentsReportDO> resultList = reportService.checkAndGetMonthReport();
        AssessmentsReportDO reqVO = Optional.ofNullable(resultList)
                                            .filter(CollUtil::isNotEmpty)
                                            .map(list -> list.get(0))
                                            .orElse(new AssessmentsReportDO());
        String reportName = String.format("%s-安全隐患报告", DateFormatUtils.format(new Date(), "yyyy年MM月"));
        reqVO.setName(reportName);
        // 隐患排查治理-隐患数
        reqVO.setVulnerabilityCount(convertToJsonStr(
                libraryService.getRiskVulnerabilityCountStatistic(RCountDateTypeEnum.MONTH, LocalDateTime.now()),
                reqVO.getVulnerabilityCount()));
        // 隐患排查治理-隐患状态统计
        reqVO.setVulnerabilityState(convertToJsonStr(
                libraryService.getRiskVulnerabilityStateStatistic(RCountDateTypeEnum.MONTH, LocalDateTime.now()),
                reqVO.getVulnerabilityState()));
        // 隐患排查治理-隐患类型
        reqVO.setVulnerabilityType(convertToJsonStr(
                libraryService.getRiskVulnerabilityTypeStatistic(RCountDateTypeEnum.MONTH, LocalDateTime.now()),
                reqVO.getVulnerabilityType()));
        // 隐患排查治理-本月隐患趋势
        reqVO.setVulnerabilityTrend(convertToJsonStr(
                libraryService.getRiskVulnerabilityTrendStatistic(RCountDateTypeEnum.MONTH, LocalDateTime.now()),
                reqVO.getVulnerabilityTrend()));
        // 隐患排查治理-隐患发生频率
        reqVO.setVulnerabilityFrequent(convertToJsonStr(
                libraryService.getRiskVulnerabilityFrequentStatistic(RCountDateTypeEnum.MONTH, LocalDateTime.now()),
                reqVO.getVulnerabilityFrequent()));
        // 隐患排查治理-隐患责任部门TOP10
        reqVO.setVulnerabilityTop(convertToJsonStr(
                libraryService.getRiskVulnerabilityTopStatistic(RCountDateTypeEnum.MONTH, LocalDateTime.now()),
                reqVO.getVulnerabilityTop()));
        // 隐患排查治理-部门整改效率TOP10
        reqVO.setVulnerabilityReformTop(convertToJsonStr(
                libraryService.getRiskVulnerabilityReformTopStatistic(RCountDateTypeEnum.MONTH, LocalDateTime.now()),
                reqVO.getVulnerabilityReformTop()));
        // 风险辨识评估-本年度辨识范围及对象
        reqVO.setRiskInfoCount(convertToJsonStr(libraryService.getRiskInfoCountStatistic(),
                                                reqVO.getRiskInfoCount()));
        // 风险辨识评估-风险等级分布
        reqVO.setRiskLevelCount(convertToJsonStr(libraryService.getRiskLevelCountStatistic(),
                                                 reqVO.getRiskLevelCount()));
        // 风险辨识评估-安全风险因素
        List<RiskFactorCountVO> riskFactorCountStatistic = new ArrayList<>();
        try {
            riskFactorCountStatistic = libraryService.getRiskFactorCountStatistic();
        } catch (Exception ignored) {

        }
        reqVO.setRiskFactorCount(convertToJsonStr(riskFactorCountStatistic, reqVO.getRiskFactorCount()));
        // 风险辨识评估-可能导致事故或未改类型TOP10
        List<RiskAccidentCountVO> riskAccidentTypeCountStatistic = new ArrayList<>();
        try {
            riskAccidentTypeCountStatistic = libraryService.getRiskAccidentTypeCountStatistic();
        } catch (Exception ignored) {

        }
        reqVO.setRiskAccidentTypeCount(convertToJsonStr(riskAccidentTypeCountStatistic, reqVO.getRiskAccidentTypeCount()));
        // 风险辨识评估-可能导致事故或未改类型TOP10
        reqVO.setRiskOperationStationCount(convertToJsonStr(libraryService.getRiskOperationStationCountStatistic()));
        if (ObjectUtil.isNull(reqVO.getId())) {
            // 设置创建时间
            reqVO.setCreateTime(LocalDateTimeUtil.now());
        }
        reqVO.setUpdateTime(LocalDateTimeUtil.now());
        
        if (log.isDebugEnabled()) {
            log.info("生成任务数据: [{}]", JSONUtil.toJsonPrettyStr(reqVO));
        }

        // 保存报告
        reportService.createAssessmentsReport(reqVO);
    }

    /**
     * 将对象转换成 JSON 字符串
     * @param obj 对象或者数组
     * @param defaultValue 默认值
     * @return JSON 字符串，不是JSON串返回空串 ""
     */
    private static String convertToJsonStr(Object obj, String defaultValue) {
        String result = convertToJsonStr(obj);
        if (JSONUtil.isTypeJSON(result)) {
            return result;
        }
        if (JSONUtil.isTypeJSON(defaultValue)){
            return defaultValue;
        }
        return StrUtil.EMPTY;
    }

    /**
     * 将对象转换成 JSON 字符串
     * @param obj 对象或者数组
     * @return JSON 字符串
     */
    private static String convertToJsonStr(Object obj) {
        return Optional.ofNullable(obj)
                       .map(JSONUtil::toJsonStr)
                       .orElse(StrUtil.EMPTY);
    }

}
