package com.sn.platform.module.risk.service.assessments;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.controller.admin.assessments.vo.*;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoReportVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskLevelCountVO;
import com.sn.platform.module.risk.dal.dataobject.vulnerabilityrecord.VulnerabilityRecordDO;
import com.sn.platform.module.risk.dal.mysql.riskinfo.RiskInfoMapper;
import com.sn.platform.module.risk.dal.mysql.vulnerabilityrecord.VulnerabilityRecordMapper;
import com.sn.platform.module.risk.enums.DictTypeConstants;
import com.sn.platform.module.risk.enums.RCountDateTypeEnum;
import com.sn.platform.module.risk.enums.riskinfo.RiskTypeEnum;
import com.sn.platform.module.risk.enums.vulnerability.VulnerabilityLevelEnum;
import com.sn.platform.module.risk.enums.vulnerability.VulnerabilityRecordStateEnum;
import com.sn.platform.module.risk.event.enums.RecordSourceTypeEnum;
import com.sn.platform.module.risk.service.riskinfo.RiskInfoService;
import com.sn.platform.module.risk.service.vulnerabilityrecord.VulnerabilityRecordService;
import com.sn.platform.module.risk.util.LocalDateTimeUtils;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.module.risk.controller.admin.assessments.vo.VulnerabilityRecordFrequentRespVO.FrequencyVO;

/**
 * <h1>风险研判库服务 impl</h1>
 * @author laona
 * @since 2023/12/18
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AssessmentsLibraryServiceImpl implements AssessmentsLibraryService {

    private final VulnerabilityRecordService recordService;
    @Lazy
    private final VulnerabilityRecordMapper recordMapper;
    private final RiskInfoService riskInfoService;
    private final RiskInfoMapper riskInfoMapper;
    private final DictDataApi dictDataApi;


    @Override
    public VulnerabilityRecordCountRespVO getRiskVulnerabilityCountStatistic(RCountDateTypeEnum dateType,
                                                                             LocalDateTime dateTime) {
        LocalDateTime[] currentMonthTimes = LocalDateTimeUtils.getTimeByType(dateType, dateTime);
        List<VulnerabilityRecordDO> currentMonthList
                = recordService.listByCreateTime(currentMonthTimes[0], currentMonthTimes[1]);
        VulnerabilityRecordCountRespVO result = VulnerabilityRecordCountRespVO.defaultVulnerabilityRecordCountRespVO();
        if (CollUtil.isEmpty(currentMonthList)) {
            // 如果当前月为空则环比为 -100%
            result.setMonthQOQ(BigDecimal.valueOf(-100));
            return result;
        }
        result.setTotal(BigDecimal.valueOf(currentMonthList.size()));
        LinkedList<CommonDimensionVO> dimensions = Lists.newLinkedList();
        Map<String, Long> dateMap = currentMonthList
                .parallelStream()
                .collect(Collectors.groupingBy(AssessmentsLibraryServiceImpl::convertAndGetVulnerabilityLevelName,
                                               Collectors.counting()));
        for (String dimension : dateMap.keySet()) {
            Long value = dateMap.getOrDefault(dimension, 0L);
            if (value == 0) {
                continue;
            }
            dimensions.addLast(CommonDimensionVO.of(dimension, BigDecimal.valueOf(value)));
        }
        // 设置结果集
        result.setList(dimensions);
        // 统计月环比
        LocalDateTime[] lastMonthTimes = LocalDateTimeUtils.getTimeByType(RCountDateTypeEnum.LAST_MONTH, dateTime);
        Long lastMonthRecordTotal = recordService.countByCreateTime(lastMonthTimes[0], lastMonthTimes[1]);
        if (ObjectUtil.isEmpty(lastMonthRecordTotal) || lastMonthRecordTotal.equals(0L)) {
            // 数据为空 or 为0，则环比为 -100%
            result.setMonthQOQ(BigDecimal.valueOf(-100));
            return result;
        }
        result.setMonthQOQ(getPercentageByQOQ(result.getTotal(), BigDecimal.valueOf(lastMonthRecordTotal)));
        return result;
    }

    @Override
    public List<CommonDimensionVO> getRiskVulnerabilityStateStatistic(RCountDateTypeEnum dateType,
                                                                      LocalDateTime dateTime) {
        LocalDateTime[] currentMonthTimes = LocalDateTimeUtils.getTimeByType(dateType, dateTime);
        List<VulnerabilityRecordDO> recordList
                = recordService.listByCreateTime(currentMonthTimes[0], currentMonthTimes[1]);
        if (CollUtil.isEmpty(recordList)) {
            return Lists.newLinkedList();
        }
        Map<String, Long> resultMap = recordList
                .parallelStream()
                .collect(Collectors.groupingBy(AssessmentsLibraryServiceImpl::convertAndGetVulnerabilityRecordStateName,
                                               Collectors.counting()));
        return CommonDimensionVO.convertList(resultMap);
    }

    @Override
    public VulnerabilityRecordCountRespVO getRiskVulnerabilityTypeStatistic(RCountDateTypeEnum dateType,
                                                                            LocalDateTime dateTime) {
        LocalDateTime[] localDateTimes = LocalDateTimeUtils.getTimeByType(dateType, dateTime);
        List<CommonDimensionVO> dimensions
                = recordMapper.countDimensionByVulnerabilityType(localDateTimes[0], localDateTimes[1]);
        VulnerabilityRecordCountRespVO result = VulnerabilityRecordCountRespVO.of();
        if (CollUtil.isEmpty(dimensions)) {
            result.setTotal(BigDecimal.ZERO);
            result.setList(Lists.newArrayList());
            return result;
        }
        result.setList(dimensions);
        result.setTotal(CommonDimensionVO.getTotalByList(dimensions));
        return result;
    }

    @Override
    public VulnerabilityRecordTrendRespVO getRiskVulnerabilityTrendStatistic(RCountDateTypeEnum dateType,
                                                                             LocalDateTime dateTime) {
        LocalDateTime[] localDateTimes = LocalDateTimeUtils.getTimeByType(dateType, dateTime);
        List<CommonDimensionVO> totalList = getDimensionBySource(localDateTimes, null);
        List<CommonDimensionVO> casualPhotoList = getDimensionBySource(
                localDateTimes, RecordSourceTypeEnum.CASUAL_PHOTO.getSource());
        List<CommonDimensionVO> inspectList = getDimensionBySource(
                localDateTimes, RecordSourceTypeEnum.VULNERABILITY_HANDING.getSource());
        return VulnerabilityRecordTrendRespVO.of(totalList, casualPhotoList, inspectList);
    }
    
    private List<CommonDimensionVO> getDimensionBySourceAndPastYear(LocalDateTime[] localDateTimes, Integer source) {
        return recordMapper.countDimensionBySourcePastYear(localDateTimes[0], localDateTimes[1], source);
    }
    
    /**
     * 通过时间和来源获取维度统计数据
     * @param localDateTimes 时间区间
     * @param source 来源，详细看 {@link RecordSourceTypeEnum#getSource}
     * @return 维度统计数据
     */
    private List<CommonDimensionVO> getDimensionBySource(LocalDateTime[] localDateTimes,
                                                         Integer source) {
        return recordMapper.countDimensionBySource(localDateTimes[0], localDateTimes[1], source);
    }
    
    /**
     * <a href="https://www.tapd.cn/35323954/bugtrace/bugs/view?bug_id=1135323954001001973">
     *     【【风险研判库】随手拍和安全检查的本月日均、本月周均、上月总数、上月日均和上月周均统计错】</a>
     * <p>
     * 本月日均、本月周均也是统计错误，已和产品确认过，需求如下：
     * 本月日均：今天几号，除以几，保留2位小数
     * 本月周均：1-7号除1，8-14号除2，15-21号除3，22-28号除4，29号以后除5，保留2位小数
     * <p>
     * @param dateType {@link RCountDateTypeEnum}日期类型
     * @param dateTime 指定时间
     */
    @Override
    public VulnerabilityRecordFrequentRespVO getRiskVulnerabilityFrequentStatistic(RCountDateTypeEnum dateType,
                                                                                   LocalDateTime dateTime) {
        LocalDateTime[] currMonthTimes = LocalDateTimeUtils.getTimeByType(dateType, dateTime);
        LocalDateTime[] lastMonthTimes = LocalDateTimeUtils.getTimeByType(RCountDateTypeEnum.LAST_MONTH, dateTime);

        // 距离月初1号多少天
        BigDecimal currDayOfMonthOffset = getDayOfMonthOffset(dateTime);
        // 上个月多少天
        BigDecimal lastDayOfMonthOffset = getDayOfMonthOffset(lastMonthTimes[1]);
        
        // 距离月初1号多少周
        // 按照产品经理规定。本月周均：1-7号除1，8-14号除2，15-21号除3，22-28号除4，29号以后除5，保留2位小数
        BigDecimal currWeekOfMonthOffset = getWeekOfMonthOffset(currDayOfMonthOffset.intValue());
        // 上月应该取最后一天
        BigDecimal lastWeekOfMonthOffset = getWeekOfLastMonthOffset(lastMonthTimes[1]);

        // 随手拍
        BigDecimal currMonthCasualPhotoCount = getRecordCountByTimeAndSource(
                currMonthTimes, RecordSourceTypeEnum.CASUAL_PHOTO);
        BigDecimal lastMonthCasualPhotoCount = getRecordCountByTimeAndSource(
                lastMonthTimes, RecordSourceTypeEnum.CASUAL_PHOTO);
        FrequencyVO casualPhotoResult = FrequencyVO.defaultFrequencyVO();
        // 随手拍-当月总量
        casualPhotoResult.setCurrMonthTotal(currMonthCasualPhotoCount);
        // 随手拍-上月总量
        casualPhotoResult.setLastMonthTotal(lastMonthCasualPhotoCount);
        // 随手拍-当月日均
        casualPhotoResult.setCurrMonthAvgDay(
                currMonthCasualPhotoCount.divide(currDayOfMonthOffset, 2, RoundingMode.HALF_UP));
        // 随手拍-当月周均
        casualPhotoResult.setCurrMonthAvgWeek(
                currMonthCasualPhotoCount.divide(currWeekOfMonthOffset, 2, RoundingMode.HALF_UP));
        // 随手拍-上月日均
        casualPhotoResult.setLastMonthAvgDay(
                lastMonthCasualPhotoCount.divide(lastDayOfMonthOffset, 2, RoundingMode.HALF_UP));
        // 随手拍-上月周均
        casualPhotoResult.setLastMonthAvgWeek(
                lastMonthCasualPhotoCount.divide(lastWeekOfMonthOffset, 2, RoundingMode.HALF_UP));
        // 随手拍-月环比
        if (!Objects.equals(lastMonthCasualPhotoCount, BigDecimal.ZERO)) {
            casualPhotoResult.setMonthQOQ(
                    getPercentageByQOQ(casualPhotoResult.getCurrMonthTotal(), casualPhotoResult.getLastMonthTotal()));
        }

        // 安全检查计划
        BigDecimal currMonthInspectCount = getRecordCountByTimeAndSource(
                currMonthTimes, RecordSourceTypeEnum.VULNERABILITY_HANDING);
        BigDecimal lastMonthInspectCount = getRecordCountByTimeAndSource(
                lastMonthTimes, RecordSourceTypeEnum.VULNERABILITY_HANDING);
        FrequencyVO inspectsResult = FrequencyVO.defaultFrequencyVO();
        // 安全检查计划-当月总量
        inspectsResult.setCurrMonthTotal(currMonthInspectCount);
        // 安全检查计划-上月总量
        inspectsResult.setLastMonthTotal(lastMonthInspectCount);

        // 随手拍-当月日均
        inspectsResult.setCurrMonthAvgDay(
                currMonthInspectCount.divide(currDayOfMonthOffset, 2, RoundingMode.HALF_UP));
        // 随手拍-当月周均
        inspectsResult.setCurrMonthAvgWeek(
                currMonthInspectCount.divide(currWeekOfMonthOffset, 2, RoundingMode.HALF_UP));
        // 随手拍-上月日均
        inspectsResult.setLastMonthAvgDay(
                lastMonthInspectCount.divide(lastDayOfMonthOffset, 2, RoundingMode.HALF_UP));
        // 随手拍-上月周均
        inspectsResult.setLastMonthAvgWeek(
                lastMonthInspectCount.divide(lastWeekOfMonthOffset, 2, RoundingMode.HALF_UP));
        // 随手拍-月环比
        if (!Objects.equals(lastMonthInspectCount, BigDecimal.ZERO)) {
            inspectsResult.setMonthQOQ(
                    getPercentageByQOQ(inspectsResult.getCurrMonthTotal(), inspectsResult.getLastMonthTotal()));
        }

        return VulnerabilityRecordFrequentRespVO.of(casualPhotoResult, inspectsResult);
    }

    @Override
    public List<VulnerabilityRecordTopRespVO> getRiskVulnerabilityTopStatistic(RCountDateTypeEnum dateType,
                                                                               LocalDateTime dateTime) {
        LocalDateTime[] currMonthTimes = LocalDateTimeUtils.getTimeByType(dateType, dateTime);
        LocalDateTime[] lastMonthTimes = LocalDateTimeUtils.getTimeByType(RCountDateTypeEnum.LAST_MONTH, dateTime);
        List<VulnerabilityRecordTopRespVO> currMonthList
                = recordMapper.countDimensionByVulnerabilityReformDept(currMonthTimes[0], currMonthTimes[1]);
        Map<String, BigDecimal> lastWeekMap = recordMapper
                .countDimensionByVulnerabilityReformDept(lastMonthTimes[0], lastMonthTimes[1])
                .stream()
                .collect(Collectors.toMap(VulnerabilityRecordTopRespVO::getDimension,
                                          VulnerabilityRecordTopRespVO::getValue));
        // 当月的所有数量
        Long total = recordMapper.selectCount(
                Wrappers.lambdaQuery(VulnerabilityRecordDO.class)
                        .between(VulnerabilityRecordDO::getCreateTime, currMonthTimes[0], currMonthTimes[1])
        );
        // 处理环比
        currMonthList.forEach(curr -> {
            BigDecimal lastWeekValue = lastWeekMap.getOrDefault(curr.getDimension(), BigDecimal.ZERO);
            BigDecimal currWeekValue = curr.getValue();
            if (BigDecimal.ZERO.equals(lastWeekValue)) {
                if (BigDecimal.ZERO.equals(currWeekValue)) {
                    curr.setMonthQOQ(BigDecimal.ZERO);
                } else {
                    curr.setMonthQOQ(BigDecimal.valueOf(100));
                }
            } else {
                if (BigDecimal.ZERO.equals(currWeekValue)) {
                    curr.setMonthQOQ(BigDecimal.valueOf(-100));
                } else {
                    curr.setMonthQOQ(getPercentageByQOQ(curr.getValue(), lastWeekValue));
                }
            }
            BigDecimal rate = BigDecimal.ZERO;
            if (total > 0) {
                rate = curr.getValue().multiply(BigDecimal.valueOf(100))
                        .divide(BigDecimal.valueOf(total), 2, RoundingMode.HALF_UP);
            }
            curr.setRate(rate);
        });
        return currMonthList;
    }
    
    @Override
    public List<VulnerabilityRecordReformTopRespVO> getRiskVulnerabilityReformTopStatistic(RCountDateTypeEnum dateType,
                                                                                           LocalDateTime dateTime) {
        LocalDateTime[] currMonthTimes = LocalDateTimeUtils.getTimeByType(dateType, dateTime);
        List<VulnerabilityRecordReformTopVO> currMonthList
                = recordMapper.countDimensionByVulnerabilityReformDeptFinished(currMonthTimes[0], currMonthTimes[1]);
        BigDecimal total = Optional.ofNullable(currMonthList)
                .orElse(Lists.newArrayList())
                .stream()
                .map(VulnerabilityRecordReformTopVO::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return Optional.ofNullable(currMonthList)
                .orElse(new ArrayList<>())
                .stream()
                .map(r -> {
                    BigDecimal rate = BigDecimal.ZERO;
                    if (rate.equals(total)) {
                        return VulnerabilityRecordReformTopRespVO.of(r.getDeptName(), r.getFinished(), rate);
                    }
                    return VulnerabilityRecordReformTopRespVO.of(
                            r.getDeptName(),
                            r.getFinished(),
                            r.getFinished()
                                    .multiply(BigDecimal.valueOf(100))
                                    .divide(total, 2, RoundingMode.HALF_UP)
                    );
                })
                .collect(Collectors.toList());
    }

    @Override
    public RiskInfoCountRespVO getRiskInfoCountStatistic() {
        RiskInfoCountRespVO result = new RiskInfoCountRespVO();
        result.setRiskRangeTotal(BigDecimal.valueOf(
                riskInfoMapper.getRiskInfoCount(new RiskInfoReportVO().setType(RiskTypeEnum.RISK_RANGE.getKey()))
        ));
        result.setRiskObjectTotal(BigDecimal.valueOf(
                riskInfoMapper.getRiskInfoCount(new RiskInfoReportVO().setType(RiskTypeEnum.RISK_OBJECT.getKey()))
        ));
        //不可接受
        BigDecimal noRisk = new BigDecimal(riskInfoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                                .setNoRisk(0)));
        //可接受
        BigDecimal risk = new BigDecimal(riskInfoMapper.getRiskInfoCount(
                new RiskInfoReportVO().setType(RiskTypeEnum.RISK.getKey())
                .setNoRisk(1)));
        BigDecimal riskTotal = noRisk.add(risk);
        result.setRiskAcceptTotal(risk);
        result.setRiskRejectTotal(noRisk);
        result.setAcceptPercent(riskTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                                    : noRisk.divide(riskTotal, 4, RoundingMode.HALF_UP)
                                            .multiply(BigDecimal.valueOf(100)));
        if (BigDecimal.ZERO.equals(noRisk)) {
            result.setRejectPercent(BigDecimal.ZERO);
        } else {
            result.setRejectPercent(BigDecimal.valueOf(100).subtract(result.getAcceptPercent()));
        }
        result.setTotal(Optional.of(result.getRiskRangeTotal()).orElse(BigDecimal.ZERO)
                                .add(Optional.of(result.getRiskObjectTotal()).orElse(BigDecimal.ZERO)));

        // TODO: 年同比

        return result;
    }

    @Override
    public RiskInfoLevelRespVO getRiskLevelCountStatistic() {
        RiskLevelCountVO riskLevelCount = riskInfoService.getRiskLevelCount(null);
        return BeanUtil.copyProperties(riskLevelCount, RiskInfoLevelRespVO.class);
    }

    @Override
    public List<RiskFactorCountVO> getRiskFactorCountStatistic() {
        List<RiskFactorCountVO> riskFactorList = new ArrayList<>();
        // FIXME: 月度报告定时任务远程调用失败。原因未明
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(new DictDataReqDTO()
                .setDictType(DictTypeConstants.RISK_SECURITY_FACTOR));
        // 禁止使用 checkData, 定时任务会中断。
        List<DictDataRespDTO> list = Optional.ofNullable(dictList)
                                             .map(CommonResult::getData)
                                             .orElse(Lists.newArrayList());
        list.forEach(dto -> {
            RiskFactorCountVO vo = new RiskFactorCountVO();
            vo.setDictName(dto.getLabel());
            vo.setDictKey(dto.getValue());
            vo.setNumber(riskInfoMapper.getRiskInfoCount(new RiskInfoReportVO().setFactorType(dto.getValue())));
            riskFactorList.add(vo);
        });
        return riskFactorList;
    }

    @Override
    public List<RiskAccidentCountVO> getRiskAccidentTypeCountStatistic() {
        List<RiskAccidentCountVO> riskAccidentList = new ArrayList<>();
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(new DictDataReqDTO()
                .setDictType(DictTypeConstants.KNOWL_INCIDENT_TYPE));
        List<DictDataRespDTO> list = Optional.ofNullable(dictList)
                .map(CommonResult::getData)
                .orElse(Lists.newArrayList());
        long total = 0L;
        for(DictDataRespDTO dto: list){
            RiskAccidentCountVO vo = new RiskAccidentCountVO();
            vo.setDictName(dto.getLabel());
            vo.setDictKey(dto.getValue());
            vo.setNumber(riskInfoMapper.getRiskInfoCount(new RiskInfoReportVO().setDetailHarm(dto.getValue())));
            riskAccidentList.add(vo);
            total += vo.getNumber();
        }
        if(CollUtil.isNotEmpty(riskAccidentList)){
            //排序
            Collections.sort(riskAccidentList);
            //排序后获取Top10
            List<RiskAccidentCountVO> laterList = riskAccidentList.subList(0, Math.min(10, riskAccidentList.size()));
            for(RiskAccidentCountVO vo: laterList){
                BigDecimal decimalTotal = BigDecimal.valueOf(total);
                BigDecimal decimalValue = BigDecimal.valueOf(vo.getNumber());
                vo.setPercent(decimalTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                        : decimalValue.divide(decimalTotal, 4, RoundingMode.HALF_UP)
                        .multiply(BigDecimal.valueOf(100)));
            }
            riskAccidentList = laterList;
        }
        return riskAccidentList;
    }

    @Override
    public List<RiskOperationCountVO> getRiskOperationStationCountStatistic() {
        List<RiskOperationCountVO> riskOperationList = riskInfoMapper.getRiskOperationStationCount();
        if(CollUtil.isNotEmpty(riskOperationList)){
            //排序
            Collections.sort(riskOperationList);
            //排序后获取Top10
            riskOperationList = riskOperationList.subList(0, Math.min(10, riskOperationList.size()));
        }
        return riskOperationList;
    }
    
    @Override
    public VulnerabilityRecordTrendRespVO countVulnerabilityRecordByPastYear(RCountDateTypeEnum dateType, LocalDateTime dateTime) {
        LocalDateTime[] localDateTimes = LocalDateTimeUtils.getTimeByType(dateType, dateTime);
        List<CommonDimensionVO> casualPhotoList = getDimensionBySourceAndPastYear(
                localDateTimes, RecordSourceTypeEnum.CASUAL_PHOTO.getSource());
        List<CommonDimensionVO> inspectList = getDimensionBySourceAndPastYear(
                localDateTimes, RecordSourceTypeEnum.VULNERABILITY_HANDING.getSource());
        return VulnerabilityRecordTrendRespVO.of(null, casualPhotoList, inspectList);
    }
    
    /**
     * 通过时间判断指定时间距离月初是第几周，如果是过去月份则返回当月周数
     * @param dayOfMonth 当前天数
     * @return 距离一号的周数，范围: [1, 5]
     */
    private BigDecimal getWeekOfMonthOffset(int dayOfMonth) {
        return BigDecimal.valueOf((dayOfMonth - 1) / 7 + 1);
    }
    
    /**
     * 通过时间判断指定时间距离月初是第几周，如果是过去月份则返回当月周数
     * @param dateTime 带判断时间
     * @return 距离一号的周数，范围: [1, 5]
     */
    @SuppressWarnings("unused")
    private BigDecimal getWeekOfMonthOffset(LocalDateTime dateTime) {
        int dayOfMonth = dateTime.getDayOfMonth();
        return BigDecimal.valueOf((dayOfMonth - 1) / 7 + 1);
    }
    
    /**
     * 通过时间判断指定时间距离月初是第几周，如果是过去月份则返回当月周数
     * @param dateTime 带判断时间
     * @return 距离一号的周数（恒大于0）
     */
    private BigDecimal getWeekOfLastMonthOffset(LocalDateTime dateTime) {
        LocalDateTime[] lastMonth = LocalDateTimeUtils.currentMonth(dateTime);
        int dayOfMonth = lastMonth[1].getDayOfMonth();
        // 向上取整
        return BigDecimal.valueOf(dayOfMonth).divide(BigDecimal.valueOf(7), 0, RoundingMode.UP);
    }
    
    /**
     * 通过时间判断指定时间距离月初1号多少天，如果是过去月份则返回当月总天数
     * @param dateTime 带判断时间
     * @return 距离一号的天数（恒大于0）
     */
    private BigDecimal getDayOfMonthOffset(LocalDateTime dateTime) {
        Month month = dateTime.getMonth();
        Month currentMonth = LocalDateTimeUtil.now().getMonth();
        if (Objects.equals(month, currentMonth)
                && Objects.equals(dateTime.getYear(), LocalDateTimeUtil.now().getYear())) {
            // 获取当天日期就是当月天数
            return BigDecimal.valueOf(LocalDateTimeUtil.now().getDayOfMonth());
        } else {
            // 获取当月最后一天日期就是天数
            return BigDecimal.valueOf(
                    LocalDateTimeUtil.endOfDay(dateTime.with(TemporalAdjusters.lastDayOfMonth()))
                                     .getDayOfMonth()
            );
        }
    }

    /**
     * 通过时间和数据来源统计数据数量
     * @param currMonthTimes 时间段
     * @param sourceTypeEnum 来源，详细看 {@link RecordSourceTypeEnum#getSource}
     * @return 数量(不会为 null)
     */
    private BigDecimal getRecordCountByTimeAndSource(LocalDateTime[] currMonthTimes,
                                                     RecordSourceTypeEnum sourceTypeEnum) {
        return Optional.of(
                               recordService.count(
                                       Wrappers.<VulnerabilityRecordDO>lambdaQuery()
                                               .between(VulnerabilityRecordDO::getCreateTime,
                                                        currMonthTimes[0], currMonthTimes[1])
                                               .eq(VulnerabilityRecordDO::getSource, sourceTypeEnum.getSource())
                               )
                       ).map(BigDecimal::valueOf)
                       .orElse(BigDecimal.ZERO);
    }

    /**
     * 获取隐患记录状态名称
     * @param recordDO 隐患汇总数据
     * @return 隐患记录状态名称，详细见 {@link VulnerabilityRecordStateEnum} 隐患记录状态
     */
    private static String convertAndGetVulnerabilityRecordStateName(VulnerabilityRecordDO recordDO) {
        Integer state = Optional.ofNullable(recordDO.getState())
                                .orElse(VulnerabilityRecordStateEnum.UNKNOWN.getCode());
        return VulnerabilityRecordStateEnum.getNameByCode(state);
    }


    /**
     * 获取环比百分数值部分
     * @param current 当前数值
     * @param last 上一次数值
     * @return 环比(百分数值部分)
     */
    private static BigDecimal getPercentageByQOQ(BigDecimal current, BigDecimal last) {
        return current.subtract(last)
                      .divide(last, 2, RoundingMode.HALF_UP)
                      .multiply(BigDecimal.valueOf(100));
    }

    /**
     * 获取隐患等级名称
     * @param recordDO 隐患汇总数据
     * @return 隐患等级名称，详细见 {@link VulnerabilityLevelEnum} 隐患级别
     */
    private static String convertAndGetVulnerabilityLevelName(VulnerabilityRecordDO recordDO) {
        Integer level = Optional.ofNullable(recordDO.getVulnerabilityLevel())
                                .map(Integer::parseInt)
                                .orElse(VulnerabilityLevelEnum.UNKNOWN.getCode());
        return VulnerabilityLevelEnum.getLevelName(level);
    }

}
