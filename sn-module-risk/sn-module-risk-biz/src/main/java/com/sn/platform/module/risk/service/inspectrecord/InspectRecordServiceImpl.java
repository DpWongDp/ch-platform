package com.sn.platform.module.risk.service.inspectrecord;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.*;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectRespVO;
import com.sn.platform.module.risk.convert.inspectplan.InspectPlanConvert;
import com.sn.platform.module.risk.convert.inspectplanbind.InspectPlanBindConvert;
import com.sn.platform.module.risk.convert.inspectrecord.InspectRecordConvert;
import com.sn.platform.module.risk.convert.vulnerabilityhandling.VulnerabilityHandlingConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import com.sn.platform.module.risk.dal.mysql.inspectrecord.InspectRecordMapper;
import com.sn.platform.module.risk.enums.RCountDateTypeEnum;
import com.sn.platform.module.risk.enums.inspectrecord.InspectRecordResultEnum;
import com.sn.platform.module.risk.enums.inspectrecord.InspectRecordStateEnum;
import com.sn.platform.module.risk.enums.inspectrecord.RecordInspectState;
import com.sn.platform.module.risk.event.inspectrecord.InspectRecordEvent;
import com.sn.platform.module.risk.service.inspectplan.InspectPlanService;
import com.sn.platform.module.risk.service.inspectrecordprojectbind.InspectRecordProjectBindService;
import com.sn.platform.module.risk.service.inspectsignin.InspectSignInService;
import com.sn.platform.module.risk.service.project.CheckProjectService;
import com.sn.platform.module.risk.service.vulnerabilityhandling.VulnerabilityHandlingService;
import com.sn.platform.module.risk.util.LocalDateTimeUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.apache.http.util.Asserts;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_RECORD_CANNT_MODIFY_EXISTS;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_RECORD_NOT_EXISTS;

/**
 * 安全检查记录 Service 实现类
 *
 * @author 广西文船
 */
@Slf4j
@Service
@Validated
public class InspectRecordServiceImpl extends ServiceImpl<InspectRecordMapper, InspectRecordDO>
        implements InspectRecordService {
    
    @Resource
    private InspectRecordMapper inspectRecordMapper;
    @Resource
    private VulnerabilityHandlingService handlingService;
    @Resource
    private InspectRecordProjectBindService recordProjectBindService;
    @Resource
    @Lazy
    private InspectPlanService planService;
    @Resource
    private CheckProjectService projectService;
    @Resource
    private ApplicationEventPublisher publisher;
    @Resource
    @Lazy
    private InspectSignInService signInService;
    
    @Override
    public Long createInspectRecord(InspectRecordCreateReqVO createReqVO) {
        // 插入
        InspectRecordDO inspectRecord = InspectRecordConvert.INSTANCE.convert(createReqVO);
        inspectRecordMapper.insert(inspectRecord);
        
        // 推送事件
        this.publish(inspectRecord);
        // 返回
        return inspectRecord.getId();
    }
    
    @SuppressWarnings("all")
    @Transactional
    @Override
    public void updateInspectRecord(InspectRecordUpdateReqVO updateReqVO) {
        // 校验存在
        InspectRecordDO inspectRecordDO = validateInspectRecordExists(updateReqVO.getId());
        // 已经提交的记录不允许修改。
        if (inspectRecordDO.getInspectState() == RecordInspectState.CHECKED) {
            if (log.isDebugEnabled()) {
                log.info("已经提交的记录不允许修改: [{}]", updateReqVO.getId());
            }
            throw exception(INSPECT_RECORD_CANNT_MODIFY_EXISTS);
        }
        // 更新
        InspectRecordDO updateObj = InspectRecordConvert.INSTANCE.convert(updateReqVO);
        inspectRecordMapper.updateById(updateObj);
        // 没有检查项目的数据不进行更新（检查结果存放到绑定关系中，故没有数据不能进行删除，否则会直接删除绑定关系）
        if (ObjectUtil.isAllEmpty(updateReqVO, updateReqVO.getProjectResultList())) {
            return;
        }
        updateReqVO.getProjectResultList()
                .forEach(bind -> {
                    // 2024年4月1日：绑定关系需要从 InspectPlanBindDO 改成 InspectRecordProjectBindDO
                    List<InspectRecordProjectBindDO> list = recordProjectBindService.list(
                            Wrappers.<InspectRecordProjectBindDO>lambdaUpdate()
                                    .eq(InspectRecordProjectBindDO::getInspectRecordId, updateReqVO.getId())
                                    .eq(InspectRecordProjectBindDO::getProjectId, bind.getProjectId())
                                    .eq(InspectRecordProjectBindDO::getPlanId, bind.getPlanId())
                    );
                    list.forEach(bindDO -> {
                        // 更新检查结果，隐患问题描述，整改前照片等字段
                        Optional.ofNullable(bind.getInspectResult()).ifPresent(bindDO::setInspectResult);
                        Optional.ofNullable(bind.getBeforeReform()).ifPresent(bindDO::setBeforeReform);
                        Optional.ofNullable(bind.getDescription()).ifPresent(bindDO::setDescription);
                        Optional.ofNullable(bind.getReformId()).ifPresent(bindDO::setReformId);
                        Optional.ofNullable(bind.getReformName()).ifPresent(bindDO::setReformName);
                        recordProjectBindService.updateById(bindDO);
                    });
                });
    }
    
    @Override
    public void deleteInspectRecord(Long id) {
        // 校验存在
        validateInspectRecordExists(id);
        // 删除
        inspectRecordMapper.deleteById(id);
        // 删除签名信息
        signInService.deleteByRecord(id);
    }
    
    private InspectRecordDO validateInspectRecordExists(Long id) {
        InspectRecordDO inspectRecordDO = inspectRecordMapper.selectById(id);
        if (inspectRecordDO == null) {
            throw exception(INSPECT_RECORD_NOT_EXISTS);
        }
        return inspectRecordDO;
    }
    
    @Override
    public void deleteBatchInspectRecord(Set<Long> ids) {
        // 校验存在
        validateInspectRecordExists(ids);
        // 删除
        inspectRecordMapper.deleteBatchIds(ids);
    }
    
    private void validateInspectRecordExists(Set<Long> ids) {
        Set<Long> idResult = inspectRecordMapper
                .selectList(InspectRecordDO::getId, ids)
                .stream()
                .map(InspectRecordDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    INSPECT_RECORD_NOT_EXISTS.getCode(),
                    INSPECT_RECORD_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }
    
    @Override
    public InspectRecordDO getInspectRecord(Long id) {
        return inspectRecordMapper.selectById(id);
    }
    
    @Override
    public List<InspectRecordDO> getInspectRecordList(Collection<Long> ids) {
        return inspectRecordMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<InspectRecordDO> getInspectRecordPage(InspectRecordPageReqVO pageReqVO) {
        return inspectRecordMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<InspectRecordDO> getInspectRecordList(InspectRecordExportReqVO exportReqVO) {
        return inspectRecordMapper.selectList(exportReqVO);
    }
    
    @SuppressWarnings("all")
    @Transactional
    @Override
    public void submitInspectRecord(InspectRecordUpdateReqVO updateReqVO) {
        // 校验存在
        InspectRecordDO inspectRecordDO = validateInspectRecordExists(updateReqVO.getId());
        if (inspectRecordDO.getInspectState() == RecordInspectState.CHECKED) {
            throw exception(INSPECT_RECORD_CANNT_MODIFY_EXISTS);
        }
        // 更新
        InspectRecordDO updateObj = InspectRecordConvert.INSTANCE.convert(updateReqVO);
        // 从安全检查记录中获取所有检查项目信息
        List<InspectRecordProjectBindDO> inspectPlanBindList = recordProjectBindService.list(
                Wrappers.<InspectRecordProjectBindDO>lambdaQuery()
                        .eq(InspectRecordProjectBindDO::getInspectRecordId, updateObj.getId())
        );
        
        Map<Long, InspectRecordProjectBindCreateReqVO> bindCreateReqMap = Optional.of(updateReqVO.getProjectResultList())
                .get()
                .stream()
                .collect(Collectors.toMap(InspectRecordProjectBindCreateReqVO::getProjectId, Function.identity()));
        List<InspectRecordProjectBindUpdateReqVO> recordProjectBindUpdateReqVOS = inspectPlanBindList.stream().map(bind -> {
            InspectRecordProjectBindCreateReqVO reqVO = bindCreateReqMap.get(bind.getProjectId());
            Integer inspectResult = reqVO.getInspectResult();
            Asserts.notNull(inspectResult, "检查结果:[inspectResult]");
            bind.setInspectResult(reqVO.getInspectResult());
            // 检查不合格
            if (inspectResult == InspectRecordResultEnum.UNQUALIFIED.ordinal()) {
                Asserts.notBlank(reqVO.getDescription(), "隐患描述:[description]");
                bind.setDescription(reqVO.getDescription());
                Asserts.notBlank(reqVO.getBeforeReform(), "整改前照片:[beforeReform]");
                bind.setBeforeReform(reqVO.getBeforeReform());
                // 不合格的检查项目需要单独指定隐患整改人 2024年5月28日
                Asserts.notNull(reqVO.getReformId(), "隐患整改人:[reformId]");
                bind.setReformId(reqVO.getReformId());
                Asserts.notBlank(reqVO.getReformName(), "隐患整改人名:[reformName]");
                bind.setReformName(reqVO.getReformName());
            }
            InspectRecordProjectBindUpdateReqVO result = InspectPlanBindConvert.INSTANCE.convert3(bind);
            Optional.ofNullable(projectService.getCheckProject(result.getProjectId()))
                    .ifPresent(r -> {
                        result.setVulnerabilityLevel(r.getVulnerabilityLevel());
                        result.setVulnerabilityTypeId(r.getVulnerabilityTypeId());
                        result.setVulnerabilityTypeName(r.getVulnerabilityTypeName());
                    });
            // 安全检查记录 ID
            result.setInspectRecordId(inspectRecordDO.getId());
            return result;
        }).collect(Collectors.toList());
        recordProjectBindUpdateReqVOS.forEach(recordProjectBindService::updateInspectRecordProjectBind);
        // 更新安全检查记录状态为已检查
        updateObj.setInspectState(RecordInspectState.CHECKED);
        updateObj.setResult(getInspectResult(
                count(recordProjectBindUpdateReqVOS,
                      v -> Objects.equals(InspectRecordResultEnum.UNQUALIFIED.ordinal(),v.getInspectResult())))
        );
        // 2024年4月12日: 检查时间为当前检查日期
        updateObj.setInspectDate(new Date());
        // 签发时间
        updateObj.setAssessmentTime(LocalDateTimeUtil.now());
        inspectRecordMapper.updateById(updateObj);
        // 需要生成隐患处理记录
        recordProjectBindUpdateReqVOS
                .stream()
                // 不合格需要生成隐患处理数据
                .filter(req -> Objects.equals(InspectRecordResultEnum.UNQUALIFIED.ordinal(), req.getInspectResult()))
                .map(req -> VulnerabilityHandlingConvert.INSTANCE.convert(updateObj, req))
                .forEach(c -> handlingService.createVulnerabilityHandling(c));
        
        // 推送事件
        this.publish(updateObj);
    }
    
    /**
     * 获取集合中满足条件的元素数量
     * @param list 集合
     * @param filter 过滤条件
     * @return 数量
     * @param <T> 集合类型
     * @param <R> boolean 类型
     */
    private <T, R extends Boolean> Long count(Collection<T> list, Function<T, R> filter) {
        return list.stream().filter(filter::apply).count();
    }
    
    /**
     * 通过不及格数量获取记录检查结果
     * @param count 不及格数量
     * @return count > 0 检查不合格, count <= 0 || count == null 检查合格
     */
    private String getInspectResult(Long count) {
        return (ObjectUtil.isEmpty(count) || count == 0)
                ? InspectRecordResultEnum.QUALIFIED.getResult()
                : InspectRecordResultEnum.UNQUALIFIED.getResult();
    }
    
    @Override
    public void fillDetail(InspectRecordRespVO result) {
        if (ObjectUtil.isNull(result)) {
            return;
        }
        InspectPlanDO inspectPlan = planService.getInspectPlan(result.getPlanId());
        if (ObjectUtil.isNull(inspectPlan)) {
            if (log.isDebugEnabled()) {
                log.info("安全检查计划不存在: [{}]", JSONObject.toJSON(inspectPlan));
                return;
            }
        }
        result.setInspectPlan(InspectPlanConvert.INSTANCE.convert(inspectPlan));
        // 统计不及格数量
        AtomicInteger unqualifiedCounter = new AtomicInteger(0);
        
        // 2024年4月1日: 将原有的安全检查记录跟检查项目的关系绑定，使用新建的关系进行绑定并保存
        if (CollUtil.isNotEmpty(result.getProjectList())) {
            List<CheckProjectRespVO> projectList = result.getProjectList();
            projectList.forEach(pro -> {
                InspectRecordProjectBindDO recordProjectBindDO = Optional.ofNullable(
                        recordProjectBindService.getOne(
                                Wrappers.<InspectRecordProjectBindDO>lambdaQuery()
                                        .eq(InspectRecordProjectBindDO::getPlanId, result.getPlanId())
                                        .eq(InspectRecordProjectBindDO::getProjectId, pro.getId())
                                        .eq(InspectRecordProjectBindDO::getInspectRecordId, result.getId())
                        )).orElse(new InspectRecordProjectBindDO());
                pro.setInspectResult(recordProjectBindDO.getInspectResult());
                pro.setDescription(recordProjectBindDO.getDescription());
                pro.setBeforeReform(recordProjectBindDO.getBeforeReform());
                // 2024年5月28日添加返回整改人：每个检查项目都可以单独配置整改人
                pro.setReformId(recordProjectBindDO.getReformId());
                pro.setReformName(recordProjectBindDO.getReformName());
                if (ObjectUtil.isNotNull(recordProjectBindDO.getInspectResult()) && recordProjectBindDO.getInspectResult() == 0) {
                    unqualifiedCounter.incrementAndGet();
                }
            });
        }
        // 检查隐患占比=检查项目结果不合格数/检查项目总数
        if (ObjectUtil.isNull(result.getProjectList())) {
            result.setVulnerabilityRate("0");
            return;
        }
        BigDecimal vulnerabilityRate = BigDecimal.valueOf(unqualifiedCounter.get())
                .divide(BigDecimal.valueOf(result.getProjectList().size()), 4, RoundingMode.HALF_UP);
        DecimalFormat format = new DecimalFormat("0.00%");
        result.setVulnerabilityRate(format.format(vulnerabilityRate));
    }
    
    @Override
    public RInspectRecordCountRespVO countTodayInspectRecord(LocalDateTime[] today) {
        RInspectRecordCountRespVO result = RInspectRecordCountRespVO.defaultRInspectRecordCountRespVO();
        List<InspectRecordDO> todayList = getInspectRecordByTime(today[0], today[1]);
        result.setTotal(((long) todayList.size()));
        Optional.of(todayList.stream()
                        .map(InspectRecordDO::getInspectState)
                        // 检查状态(0未检查,1已检查)
                        .filter(s -> s == 1)
                        .count())
                .ifPresent(result::setInspectCount);
        List<InspectRecordDO> yesterdayList = getInspectRecordByTime(today[0].plusDays(-1), today[1].plusDays(-1));
        final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);
        if (CollUtil.isNotEmpty(yesterdayList)) {
            // 环比增长率 =（本期数－上期数）／上期数 ×100%
            BigDecimal yesterdayCount = BigDecimal.valueOf(yesterdayList.size());
            result.setDayRingRate(
                    BigDecimal.valueOf(todayList.size())
                            .subtract(yesterdayCount)
                            .multiply(ONE_HUNDRED)
                            .divide(yesterdayCount, 2, RoundingMode.HALF_UP)
            );
        } else {
            // 上期没有数值，则环比为 100%
            result.setDayRingRate(ONE_HUNDRED);
        }
        LocalDateTime[] currentWeekTime = LocalDateTimeUtils.currentWeek(today[0]);
        long currentWeekCount = countInspectRecordByTime(currentWeekTime[0], currentWeekTime[1]);
        LocalDateTime[] lastWeekTime = LocalDateTimeUtils.currentWeek(today[0].plusDays(-7));
        long lastWeekCount = countInspectRecordByTime(lastWeekTime[0], lastWeekTime[1]);
        
        if (lastWeekCount != 0) {
            result.setWeekRingRate(
                    BigDecimal.valueOf(currentWeekCount)
                            .subtract(BigDecimal.valueOf(lastWeekCount))
                            .multiply(ONE_HUNDRED)
                            .divide(BigDecimal.valueOf(lastWeekCount), 2, RoundingMode.HALF_UP)
            );
        } else {
            // 上期没有数值，则环比为 100%
            result.setWeekRingRate(ONE_HUNDRED);
        }
        
        // 完成率 = 已检查数量 / 总数
        if (result.getTotal() != 0) {
            result.setFinishedRate(
                    BigDecimal.valueOf(result.getInspectCount())
                            .multiply(ONE_HUNDRED)
                            .divide(BigDecimal.valueOf(result.getTotal()), 2, RoundingMode.HALF_UP)
            );
        }
        return result;
    }
    
    /**
     * 合格数/所有已检查数(即合格数+不合格数）*100%
     */
    @Override
    public RInspectRecordInspectResultRespVO countInspectRecordResultRate(RCountDateTypeEnum countType) {
        RInspectRecordInspectResultRespVO result
                = RInspectRecordInspectResultRespVO.defaultRInspectRecordInspectResultRespVO();
        LocalDateTime[] localDateTime = LocalDateTimeUtils.getTimeByType(countType);
        long total = this.count(
                Wrappers.<InspectRecordDO>lambdaQuery()
                        .between(InspectRecordDO::getCreateTime, localDateTime[0], localDateTime[1])
                        .eq(InspectRecordDO::getInspectState, RecordInspectState.CHECKED)
        );
        if (0 == total) {
            return result;
        }
        long successCount = this.count(
                Wrappers.<InspectRecordDO>lambdaQuery()
                        .between(InspectRecordDO::getCreateTime, localDateTime[0], localDateTime[1])
                        .eq(InspectRecordDO::getResult, InspectRecordResultEnum.QUALIFIED.getResult())
        );
        result.setQualified(BigDecimal.valueOf(successCount));
        result.setUnqualified(BigDecimal.valueOf(total - successCount));
        result.setRate(BigDecimal.valueOf(successCount)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(total), 2, RoundingMode.HALF_UP));
        return result;
    }
    
    @Override
    public RReformRespVO countReformResultByType(RCountDateTypeEnum countType) {
        RReformRespVO result = RReformRespVO.defaultRReformRespVO();
        LocalDateTime[] localDateTime = LocalDateTimeUtils.getTimeByType(countType);
        List<InspectRecordDO> dataList = this.list(
                Wrappers.<InspectRecordDO>lambdaQuery()
                        .between(InspectRecordDO::getCreateTime, localDateTime[0], localDateTime[1])
        );
        if (CollUtil.isEmpty(dataList)) {
            return result;
        }
        // 总数
        result.setTotal(((long) dataList.size()));
        result.setJudgingCount(dataList.stream()
                .map(InspectRecordDO::getState)
                .filter(InspectRecordStateEnum.JUDGING.getCode()::equals)
                .count());
        result.setFinishedCount(dataList.stream()
                .map(InspectRecordDO::getState)
                .filter(InspectRecordStateEnum.SUCCESS_ACCEPTED.getCode()::equals)
                .count());
        result.setWaitingCount(result.getJudgingCount());
        return result;
    }
    
    @Override
    public List<RInspectRecordTrendRespVO> trendReformResultByTime(RCountDateTypeEnum countType) {
        List<RInspectRecordTrendRespVO> resultList = new LinkedList<>();
        LocalDateTime[] localDateTimes = LocalDateTimeUtils.getTimeByType(countType);
        String format = LocalDateTimeUtils.getDateFormatByJavaType(countType);
        LocalDateTime startTime = localDateTimes[0];
        while (startTime.isBefore(localDateTimes[1])) {
            LocalDateTime endTime;
            // 按照类型增量
            if (RCountDateTypeEnum.RECENTLY_7DAYS.equals(countType)) {
                endTime = startTime.plusDays(1).plusSeconds(-1);
            } else if (RCountDateTypeEnum.RECENTLY_30DAYS.equals(countType)) {
                endTime = startTime.plusDays(1).plusSeconds(-1);
            } else if (RCountDateTypeEnum.RECENTLY_12MONTHS.equals(countType)) {
                endTime = startTime.plusMonths(1).plusSeconds(-1);
            } else {
                log.warn("统计类型错误: [{}]", countType.getType());
                throw exception("统计类型错误!");
            }
            long count = count(
                    Wrappers.<InspectRecordDO>lambdaQuery()
                            .between(InspectRecordDO::getCreateTime, startTime, endTime)
            );
            RInspectRecordTrendRespVO dimension = RInspectRecordTrendRespVO.of(
                    LocalDateTimeUtil.format(endTime, format),
                    BigDecimal.valueOf(count)
            );
            resultList.add(dimension);
            startTime = endTime.plusSeconds(1);
        }
        return resultList;
    }
    
    /**
     * 事件推送方法
     * 对于检查计划而言。只需要在创建和提交的时候通知到事件中心即可
     * @param data 数据(VO/DO/DTO)
     */
    private void publish(Object data) {
        // 推送事件
        InspectRecordEvent event = InspectRecordEvent.of(data);
        BeanUtil.copyProperties(data, event);
        publisher.publishEvent(event);
    }
    
    
    /**
     * 通过时间获取时间段内的数量
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 安全检查记录数量
     */
    private Long countInspectRecordByTime(LocalDateTime startTime, LocalDateTime endTime) {
        return count(
                Wrappers.<InspectRecordDO>lambdaQuery()
                        .between(InspectRecordDO::getCreateTime, startTime, endTime)
        );
    }
    
    /**
     * 通过时间获取安全检查记录
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 安全检查记录信息
     */
    private List<InspectRecordDO> getInspectRecordByTime(LocalDateTime startTime, LocalDateTime endTime) {
        return list(
                Wrappers.<InspectRecordDO>lambdaQuery()
                        .between(InspectRecordDO::getCreateTime, startTime, endTime)
        );
    }
}
