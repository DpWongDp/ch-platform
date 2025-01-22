package com.sn.platform.module.building.service.depreciationsummary;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.building.controller.admin.depreciationsummary.vo.DepreciationSummaryPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationsummary.vo.DepreciationSummaryPageRespVO;
import com.sn.platform.module.building.controller.admin.depreciationsummary.vo.DepreciationSummaryStatisticsRespVO;
import com.sn.platform.module.building.controller.admin.rcategoryconfig.vo.RcategoryConfigPageReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.depreciationdetail.DepreciationDetailDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.depreciationdetail.DepreciationDetailMapper;
import com.sn.platform.module.building.service.rcategoryconfig.RcategoryConfigService;
import jakarta.annotation.Nullable;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.async.DeferredResult;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import reactor.util.function.Tuples;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * <h1>折旧汇总</h1>
 *
 * @author laona
 * @since 2025/1/6
 */
@Slf4j
@Component
public class DepreciationSummaryImpl {

    // 批处理数量
    private static final int batchSize = 200;
    @Resource
    private AccountMapper accountMapper;
    @Resource
    private DepreciationDetailMapper depreciationDetailMapper;
    @Resource
    private RcategoryConfigService rcategoryConfigService;

    /**
     * 资产相关统计
     */
    public DepreciationSummaryStatisticsRespVO statisticsAccount() {
        Long total = accountMapper.selectCount();
        LocalDateTime[] thisYearLocalDateTime = LocalDateTimeUtils.thisYear();
        Long thisYear = accountMapper.selectCount(
                Wrappers.<AccountDO>lambdaQuery()
                        .between(AccountDO::getCreateTime, thisYearLocalDateTime[0], thisYearLocalDateTime[1])
        );
        LocalDateTime[] thisMonthLocalDateTime = LocalDateTimeUtils.thisYear();
        Long thisMonth = accountMapper.selectCount(
                Wrappers.<AccountDO>lambdaQuery()
                        .between(AccountDO::getCreateTime, thisMonthLocalDateTime[0], thisMonthLocalDateTime[1])
        );
        return DepreciationSummaryStatisticsRespVO.of(
                BigDecimal.valueOf(total),
                BigDecimal.valueOf(thisYear),
                BigDecimal.valueOf(thisMonth)
        );
    }

    /**
     * 原总值相关统计
     */
    public DepreciationSummaryStatisticsRespVO statisticsValuableOfAccount() {
        // 所有原总值
        BigDecimal originalValueTotal = getOriginalValueByTime(null);

        // 本月原总值
        LocalDateTime[] thisMonthLocalDateTime = LocalDateTimeUtils.thisMonth();
        BigDecimal thisMonthLocalDateTimeTotal = getOriginalValueByTime(thisMonthLocalDateTime);

        // 本年原总值
        LocalDateTime[] thisYearLocalDateTime = LocalDateTimeUtils.thisYear();
        BigDecimal thisYearOriginalValueTotal = getOriginalValueByTime(thisYearLocalDateTime);

        return DepreciationSummaryStatisticsRespVO.of(
                originalValueTotal, thisMonthLocalDateTimeTotal, thisYearOriginalValueTotal
        );
    }

    /**
     * 通过时间获取总原值
     * @param localDateTimes 筛选条件-时间段
     * @return 总值
     */
    private BigDecimal getOriginalValueByTime(@Nullable LocalDateTime[] localDateTimes) {
        DeferredResult<BigDecimal> deferredResult = new DeferredResult<>();
        LambdaQueryWrapper<AccountDO> queryWrapper = null;
        if (ArrayUtil.isNotEmpty(localDateTimes)) {
            queryWrapper = Wrappers.<AccountDO>lambdaQuery()
                    .between(AccountDO::getCreateTime, localDateTimes[0], localDateTimes[1]);
        }
        Long totalSize = accountMapper.selectCount(queryWrapper);
        int totalPage = (int) ((totalSize + batchSize - 1) / batchSize);
        BigDecimal total = BigDecimal.ZERO;
        DeferredResult<BigDecimal> totalDeferResult = new DeferredResult<>();
        Flux.range(0, totalPage)
                .flatMap(pageNum -> Mono.fromCallable(() -> {
                    Page<AccountDO> myPage = new Page<>(pageNum + 1, batchSize);
                    Page<AccountDO> pageResult = accountMapper.selectPage(
                            myPage,
                            Wrappers.<AccountDO>lambdaQuery()
                                    .select(AccountDO::getOriginalValue)
                    );
                    return pageResult.getRecords();
                }))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(Flux::fromIterable)
                .map(account -> BigDecimal.valueOf(Double.parseDouble(account.getOriginalValue())))
                // 忽略异常
                .onErrorResume(err -> Mono.just(BigDecimal.ZERO))
                .reduce(total, BigDecimal::add)
                .subscribe(totalDeferResult::setResult);
        return Optional.ofNullable(deferredResult.getResult())
                .map(res -> (BigDecimal) res)
                .orElse(BigDecimal.ZERO);
    }

    /**
     * 累计折旧额统计
     */
    public DepreciationSummaryStatisticsRespVO statisticsDepreciationValueOfAccount() {
        // 累计折旧额
        BigDecimal originalValueTotal = getDepreciationValueByTime(null);

        // 本月折旧额
        LocalDateTime[] thisMonthLocalDateTime = LocalDateTimeUtils.thisMonth();
        BigDecimal thisMonthLocalDateTimeTotal = getDepreciationValueByTime(thisMonthLocalDateTime);

        // 本年折旧额
        LocalDateTime[] thisYearLocalDateTime = LocalDateTimeUtils.thisYear();
        BigDecimal thisYearOriginalValueTotal = getDepreciationValueByTime(thisYearLocalDateTime);

        return DepreciationSummaryStatisticsRespVO.of(
                originalValueTotal, thisMonthLocalDateTimeTotal, thisYearOriginalValueTotal
        );
    }


    /**
     * 通过时间获取累计折旧额
     * @param localDateTimes 筛选条件-时间段
     * @return 总值
     */
    private BigDecimal getDepreciationValueByTime(@Nullable LocalDateTime[] localDateTimes) {
        DeferredResult<BigDecimal> deferredResult = new DeferredResult<>();
        LambdaQueryWrapper<DepreciationDetailDO> queryWrapper = null;
        if (ArrayUtil.isNotEmpty(localDateTimes)) {
            queryWrapper = Wrappers.<DepreciationDetailDO>lambdaQuery()
                    .between(DepreciationDetailDO::getDepreciationTime, localDateTimes[0], localDateTimes[1]);
        }
        Long totalSize = depreciationDetailMapper.selectCount(queryWrapper);

        int totalPage = (int) ((totalSize + batchSize - 1) / batchSize);
        BigDecimal total = BigDecimal.ZERO;
        DeferredResult<BigDecimal> totalDeferResult = new DeferredResult<>();
        Flux.range(0, totalPage)
                .flatMap(pageNum -> Mono.fromCallable(() -> {
                    Page<DepreciationDetailDO> myPage = new Page<>(pageNum + 1, batchSize);
                    Page<DepreciationDetailDO> pageResult = depreciationDetailMapper.selectPage(
                            myPage,
                            Wrappers.<DepreciationDetailDO>lambdaQuery()
                                    .select(DepreciationDetailDO::getDepreciationValue)
                    );
                    return pageResult.getRecords();
                }))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(Flux::fromIterable)
                .map(DepreciationDetailDO::getDepreciationValue)
                // 忽略异常
                .onErrorResume(err -> Mono.just(BigDecimal.ZERO))
                .reduce(total, BigDecimal::add)
                .subscribe(totalDeferResult::setResult);
        return Optional.ofNullable(deferredResult.getResult())
                .map(res -> (BigDecimal) res)
                .orElse(BigDecimal.ZERO);
    }

    /**
     * 残值相关统计
     */
    public DepreciationSummaryStatisticsRespVO statisticsResidualOfAccount() {
        // 总残值
        BigDecimal originalValueTotal = getResidualValueByTime(null);

        // 本月总残值
        LocalDateTime[] thisMonthLocalDateTime = LocalDateTimeUtils.thisMonth();
        BigDecimal thisMonthLocalDateTimeTotal = getResidualValueByTime(thisMonthLocalDateTime);

        // 本年总残值
        LocalDateTime[] thisYearLocalDateTime = LocalDateTimeUtils.thisYear();
        BigDecimal thisYearOriginalValueTotal = getResidualValueByTime(thisYearLocalDateTime);

        return DepreciationSummaryStatisticsRespVO.of(
                originalValueTotal, thisMonthLocalDateTimeTotal, thisYearOriginalValueTotal
        );
    }

    /**
     * 通过时间统计总残值
     * 通过计算明细中的残值总额，没有记录则残值为 0
     */
    private BigDecimal getResidualValueByTime(LocalDateTime[] localDateTimes) {
        DeferredResult<BigDecimal> deferredResult = new DeferredResult<>();
        BigDecimal total = BigDecimal.ZERO;
        LambdaQueryWrapper<DepreciationDetailDO> queryWrapper = Wrappers.<DepreciationDetailDO>lambdaQuery()
                .select(DepreciationDetailDO::getResidualValue)
                .groupBy(DepreciationDetailDO::getAccountId)
                .orderByDesc(DepreciationDetailDO::getDepreciationTime)
                .last("limit 1");
        if (ArrayUtil.isNotEmpty(localDateTimes)) {
            queryWrapper.between(DepreciationDetailDO::getDepreciationTime, localDateTimes[0], localDateTimes[1]);
        }
        List<DepreciationDetailDO> depreciationDetailDOList = depreciationDetailMapper.selectList(queryWrapper);
        Flux.fromIterable(depreciationDetailDOList)
                .flatMap(detail -> Mono.justOrEmpty(detail.getResidualValue()))
                // 忽略异常
                .onErrorResume(err -> Mono.just(BigDecimal.ZERO))
                .reduce(total, BigDecimal::add)
                .subscribe(deferredResult::setResult);
        return Optional.ofNullable(deferredResult.getResult())
                .map(res -> (BigDecimal) res)
                .orElse(BigDecimal.ZERO);
    }

    /**
     * 数据列表查询
     */
    public PageResult<DepreciationSummaryPageRespVO> statisticsPage(DepreciationSummaryPageReqVO pageReqVO) {
        RcategoryConfigPageReqVO categoryConfigPageReqVO = new RcategoryConfigPageReqVO();
        categoryConfigPageReqVO.setPageNo(pageReqVO.getPageNo());
        categoryConfigPageReqVO.setPageSize(pageReqVO.getPageSize());
        Optional.ofNullable(pageReqVO.getRcategoryCode()).ifPresent(categoryConfigPageReqVO::setRcategoryCode);
        PageResult<RcategoryConfigDO> rcategoryConfigDOPageResult
                = rcategoryConfigService.getRcategoryConfigPage(categoryConfigPageReqVO);
        if (ObjectUtil.isNull(rcategoryConfigDOPageResult) || rcategoryConfigDOPageResult.getTotal() == 0) {
            return PageResult.empty();
        }
        // 按维度统计资产
        List<DepreciationSummaryPageRespVO> dataList = rcategoryConfigDOPageResult.getList()
                .stream()
                .map(rc -> Tuples.of(rc, getAccountByCategory(rc.getId())))
                .map(tp2 -> {
                    RcategoryConfigDO configDO = tp2.getT1();
                    DepreciationSummaryPageRespVO result = DepreciationSummaryPageRespVO.ofWithDefault(
                            configDO.getId(), configDO.getRcategoryName());
                    List<AccountDO> accountDOS = tp2.getT2();
                    if (CollectionUtil.isEmpty(accountDOS)) {
                        return result;
                    }
                    // 资产数量
                    result.setAccountNum(BigDecimal.valueOf(accountDOS.size()));
                    // 原总值
                    BigDecimal originalValueTotal = accountDOS.stream()
                            .map(AccountDO::getOriginalValue)
                            .filter(NumberUtil::isNumber)
                            .map(val -> BigDecimal.valueOf(Double.parseDouble(val)))
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    result.setTotalOriginValue(originalValueTotal);
                    // 累计折旧值 + 总残值
                    BigDecimal totalDepreciationValue = BigDecimal.ZERO;
                    BigDecimal totalResidual = BigDecimal.ZERO;
                    List<DepreciationDetailDO> depreciationDetailDOList = depreciationDetailMapper.selectList(
                            Wrappers.<DepreciationDetailDO>lambdaQuery()
                                    .in(DepreciationDetailDO::getAccountId,
                                            accountDOS.stream().map(AccountDO::getId).toList())
                    );
                    if (CollectionUtil.isEmpty(depreciationDetailDOList)) {
                        return result;
                    }
                    totalDepreciationValue = depreciationDetailDOList.stream()
                            .map(DepreciationDetailDO::getDepreciationValue)
                            .reduce(totalDepreciationValue, BigDecimal::add);
                    result.setTotalDepreciationValue(totalDepreciationValue);

                    totalResidual = depreciationDetailDOList.stream()
                            .collect(Collectors.groupingBy(DepreciationDetailDO::getAccountId))
                            .values()
                            .stream()
                            .map(group -> group.stream()
                                    .map(DepreciationDetailDO::getResidualValue)
                                    .filter(Objects::nonNull)
                                    .max(BigDecimal::compareTo)
                                    .orElse(BigDecimal.ZERO))
                            .reduce(totalResidual, BigDecimal::add);
                    result.setTotalResidual(totalResidual);
                    return result;
                })
                .toList();
        return new PageResult<>(dataList, (long) CollectionUtil.size(dataList));
    }

    private List<AccountDO> getAccountByCategory(Long id) {
        return accountMapper.selectList(
                Wrappers.<AccountDO>lambdaQuery()
                        .eq(AccountDO::getPropertyTypeId, id)
        );
    }
}
