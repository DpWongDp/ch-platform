package com.sn.platform.module.building.event;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.DepreciationDetailSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.depreciationdetail.DepreciationDetailDO;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.rcategoryconfig.RcategoryConfigMapper;
import com.sn.platform.module.building.service.depreciationdetail.DepreciationDetailService;
import com.sn.platform.module.building.service.depreciationrecord.DepreciationRecordService;
import com.sn.platform.module.building.service.depreciationscheme.DepreciationSchemeService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author laona
 * @since 2025/1/3
 */
@Slf4j
@Component
@SuppressWarnings("unsage")
public class DepreciationDetailCreateEventListener {

    @Resource
    private DepreciationDetailService depreciationDetailService;
    @Resource
    private DepreciationRecordService depreciationRecordService;
    @Resource
    private DepreciationSchemeService depreciationSchemeService;
    @Resource
    private RcategoryConfigMapper rcategoryConfigMapper;
    @Resource
    private AccountMapper accountMapper;

    /**
     * 创建折旧方案明细数据时间监听器
     * <br/>
     * FIXME: 随便写写,以后再优化吧。
     */
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    @EventListener
    public void createDetailEventListener(DepreciationDetailCreateEvent<?> event) {
        Object payload = event.getPayload();
        if (payload instanceof DepreciationSchemeDO scheme) {
            // 折旧方案
            DepreciationSchemeDO schemeDO = depreciationSchemeService.getDepreciationScheme(scheme.getId());
            Assert.notNull(schemeDO, "折旧方案不存在, ID=" + scheme.getId());
            String category = schemeDO.getCategoryCode();
            String[] categoryArr = category.split(StrUtil.COMMA);
            if (ArrayUtil.isEmpty(categoryArr)) {
                log.error("[createDetailEventListener] 创建折旧明细数据失败, 折旧方案(ID=[{}])为空", schemeDO.getId());
                throw exception("创建折旧明细失败");
            }
            List<RcategoryConfigDO> rcategoryConfigDOS = rcategoryConfigMapper.selectList(
                    Wrappers.<RcategoryConfigDO>lambdaQuery()
                            .in(RcategoryConfigDO::getRcategoryCode, Set.of(categoryArr))
                            .eq(RcategoryConfigDO::getStatus, 1)
            );
            if (CollectionUtil.isEmpty(rcategoryConfigDOS)) {
                log.error("[createDetailEventListener] 创建折旧明细数据失败, 资产品类(code=[{}])为空", category);
                throw exception("创建折旧明细失败");
            }
            for (RcategoryConfigDO configDO : rcategoryConfigDOS) {
                Long cateId = configDO.getId();
                List<AccountDO> accountDOList = accountMapper.selectList(
                        Wrappers.<AccountDO>lambdaQuery()
                                .eq(AccountDO::getPropertyTypeId, cateId)
                                .eq(AccountDO::getStatus, 1));
                if (CollectionUtil.isEmpty(accountDOList)) {
                    continue;
                }
                for (AccountDO accountDO : accountDOList) {
                    // 获取最新一条明细记录
                    DepreciationDetailDO latestOne = depreciationDetailService.getOne(
                            Wrappers.<DepreciationDetailDO>lambdaQuery()
                                    .eq(DepreciationDetailDO::getAccountId, accountDO.getId())
                                    .orderBy(true, false, DepreciationDetailDO::getCreateTime)
                                    .last("limit 1")
                    );
                    DepreciationDetailSaveReqVO createReqVO = new DepreciationDetailSaveReqVO();
                    // 存在上一条最新记录
                    if (ObjectUtil.isNotNull(latestOne)) {
                        // 扣除剩余月份
                        createReqVO.setRemainingMonths(latestOne.getRemainingMonths() - 1);
                        // 判断剩余月份
                        if (latestOne.getRemainingMonths() <= 0) {
                            createReqVO.setRemainingMonths(0);
                            createReqVO.setUsageMonth(latestOne.getUsageMonth() + 1);
                            Optional.ofNullable(latestOne.getUsageMonth())
                                    .ifPresent(usageMonth -> createReqVO.setUsageMonth(usageMonth + 1));
                            createReqVO.setLatestValue(latestOne.getResidualValue());
                            createReqVO.setDepreciationValue(BigDecimal.ZERO);
                            createReqVO.setRate(BigDecimal.ZERO);
                            createReqVO.setResidualValue(BigDecimal.ZERO);
                        } else {
                            // 判断残值
                            BigDecimal lastValue = Optional.ofNullable(latestOne.getResidualValue()).orElse(BigDecimal.ZERO);
                            if (ObjectUtil.isNotNull(lastValue)) {
                                // 上次残值
                                createReqVO.setLatestValue(lastValue);
                                // 计算折旧率 >= 0 的残值
                                if (BigDecimal.ZERO.compareTo(schemeDO.getRate()) >= 0) {
                                    // 比较最低残值
                                    BigDecimal deductResidualValue = lastValue.multiply(schemeDO.getRate());
                                    BigDecimal currentResidualValue = lastValue.subtract(deductResidualValue);
                                    if (currentResidualValue.compareTo(accountDO.getLowerSalvageValue()) > 0) {
                                        createReqVO.setResidualValue(currentResidualValue);
                                        createReqVO.setRate(schemeDO.getRate());
                                        createReqVO.setDepreciationValue(deductResidualValue);
                                    } else {
                                        // 扣减额小于最小残值, 则当前残值 = 资产最小残值
                                        createReqVO.setResidualValue(accountDO.getLowerSalvageValue());
                                        createReqVO.setDepreciationValue(lastValue.subtract(accountDO.getLowerSalvageValue()));
                                        // 折旧率 = (扣减额 / 上次残值) * 100
                                        createReqVO.setRate(
                                                createReqVO.getDepreciationValue()
                                                        .multiply(BigDecimal.valueOf(100))
                                                        .divide(lastValue, 2, RoundingMode.HALF_UP)
                                        );
                                    }
                                }
                            } else {
                                Optional.ofNullable(accountDO.getOriginalValue())
                                        .filter(StrUtil::isNotBlank)
                                        .map(Double::parseDouble)
                                        .map(BigDecimal::valueOf)
                                        .ifPresent(createReqVO::setLatestValue);
                                createReqVO.setDepreciationValue(BigDecimal.ZERO);
                            }
                        }
                    } else {
                        // 当前数据没有进行过创建记录

                        // 设置残值 + 原总值
                        String originalValue = accountDO.getOriginalValue();
                        if (StrUtil.isNotBlank(originalValue)) {
                            createReqVO.setLatestValue(BigDecimal.valueOf(Double.parseDouble(originalValue)));
                            createReqVO.setOriginalValue(BigDecimal.valueOf(Double.parseDouble(originalValue)));
                        } else {
                            createReqVO.setLatestValue(BigDecimal.ZERO);
                            createReqVO.setOriginalValue(BigDecimal.ZERO);
                        }
                        // 使用月份
                        createReqVO.setUsageMonth(1);
                        // 扣除剩余月份
                        if (accountDO.getAmortizationTime() > 0) {
                            createReqVO.setRemainingMonths(accountDO.getAmortizationTime() - createReqVO.getUsageMonth());
                            // 判断残值
                            BigDecimal lastValue = createReqVO.getLatestValue();
                            if (ObjectUtil.isNotNull(lastValue)) {
                                // 上次残值
                                createReqVO.setLatestValue(lastValue);
                                // 计算折旧率 >= 0 的残值
                                if (BigDecimal.ZERO.compareTo(schemeDO.getRate()) >= 0) {
                                    // 比较最低残值
                                    BigDecimal deductResidualValue = lastValue.multiply(schemeDO.getRate());
                                    BigDecimal currentResidualValue = lastValue.subtract(deductResidualValue);
                                    if (currentResidualValue.compareTo(accountDO.getLowerSalvageValue()) > 0) {
                                        createReqVO.setResidualValue(currentResidualValue);
                                        createReqVO.setRate(schemeDO.getRate());
                                        createReqVO.setDepreciationValue(deductResidualValue);
                                    } else {
                                        // 扣减额小于最小残值, 则当前残值 = 资产最小残值
                                        createReqVO.setResidualValue(accountDO.getLowerSalvageValue());
                                        createReqVO.setDepreciationValue(lastValue.subtract(accountDO.getLowerSalvageValue()));
                                        // 折旧率 = (扣减额 / 上次残值) * 100
                                        createReqVO.setRate(
                                                createReqVO.getDepreciationValue()
                                                        .multiply(BigDecimal.valueOf(100))
                                                        .divide(lastValue, 2, RoundingMode.HALF_UP)
                                        );
                                    }
                                }
                            } else {
                                Optional.ofNullable(accountDO.getOriginalValue())
                                        .filter(StrUtil::isNotBlank)
                                        .map(Double::parseDouble)
                                        .map(BigDecimal::valueOf)
                                        .ifPresent(createReqVO::setLatestValue);
                                createReqVO.setDepreciationValue(BigDecimal.ZERO);
                            }
                        } else {
                            createReqVO.setRemainingMonths(0);
                            createReqVO.setUsageMonth(1);
                            Optional.ofNullable(latestOne.getUsageMonth())
                                    .ifPresent(usageMonth -> createReqVO.setUsageMonth(usageMonth + 1));
                            createReqVO.setLatestValue(latestOne.getResidualValue());
                            createReqVO.setDepreciationValue(BigDecimal.ZERO);
                            createReqVO.setRate(BigDecimal.ZERO);
                            createReqVO.setResidualValue(BigDecimal.ZERO);
                        }
                    }
                    // 通用数据构建
                    createReqVO.setCode(schemeDO.getId());
                    createReqVO.setAccountId(accountDO.getId());
                    createReqVO.setAccountCode(accountDO.getPropertyCode());
                    createReqVO.setAccountName(accountDO.getPropertyName());
                    createReqVO.setAccountCategoryId(accountDO.getPropertyTypeId());
                    createReqVO.setAccountCategoryName(accountDO.getPropertyName());
                    createReqVO.setDeptId(String.valueOf(accountDO.getUserDeptId()));
                    createReqVO.setDeptName(accountDO.getUserDeptName());
                    createReqVO.setType(0);
                    createReqVO.setSpaceId(accountDO.getSpaceId());
                    createReqVO.setSpaceName(accountDO.getSpaceName());

                    createReqVO.setBrand(configDO.getBrand());
                    createReqVO.setSpecificationModel(configDO.getSpecificationModel());
                    createReqVO.setRate(schemeDO.getRate());

                    // 最小残值、折旧额、残值、
                    createReqVO.setLowerValue(accountDO.getLowerSalvageValue());
                    createReqVO.setDepreciationTime(LocalDateTimeUtils.now());
                    if (ObjectUtil.isNotNull(accountDO.getOriginalValue())) {
                        Optional.ofNullable(accountDO.getOriginalValue())
                                .filter(StrUtil::isNotBlank)
                                .map(Double::parseDouble)
                                .map(BigDecimal::valueOf)
                                .ifPresent(createReqVO::setOriginalValue);
                    }
                    // 保存
                    depreciationDetailService.createDepreciationDetail(createReqVO);
                }
            }
        } else if (payload instanceof DepreciationRecordDO record) {
            // 处置折旧逻辑
            String id = record.getId();
            DepreciationRecordDO recordDO = depreciationRecordService.getDepreciationRecord(id);
            Assert.notNull(recordDO, "处置记录不存在, ID=" + recordDO.getId());
            List<Long> accounts = event.getAccounts();
            if (CollectionUtil.isEmpty(accounts)) {
                log.error("[createDetailEventListener] 创建折旧明细数据失败, 处置记录(ID=[{}])为空", recordDO.getId());
                throw exception("创建折旧明细失败");
            }
            List<AccountDO> accountDOList = accountMapper.selectBatchIds(accounts);
            if (CollectionUtil.isEmpty(accountDOList)) {
                log.error("[createDetailEventListener] 创建折旧明细数据失败, 资产列表为空");
                throw exception("非法资产ID列表");
            }
            for (AccountDO accountDO : accountDOList) {
                // 资产品类信息
                RcategoryConfigDO configDO = rcategoryConfigMapper.selectOne(
                        Wrappers.<RcategoryConfigDO>lambdaQuery()
                                .eq(RcategoryConfigDO::getId, accountDO.getPropertyTypeId())
                                .eq(RcategoryConfigDO::getStatus, 1)
                );

                // 需要判断是否超出核销时间 + 初次核销时间
                DepreciationDetailSaveReqVO createReqVO = new DepreciationDetailSaveReqVO();
                // 直接扣除没有占比
                createReqVO.setRate(null);

                // 获取最新一条明细记录
                DepreciationDetailDO latestOne = depreciationDetailService.getOne(
                        Wrappers.<DepreciationDetailDO>lambdaQuery()
                                .eq(DepreciationDetailDO::getAccountId, accountDO.getId())
                                .orderByDesc(DepreciationDetailDO::getCreateTime)
                                .last("limit 1")
                );
                // 资产原总价
                BigDecimal originalValue = Optional.ofNullable(accountDO.getOriginalValue()).filter(StrUtil::isNotBlank)
                        .map(Double::parseDouble)
                        .map(BigDecimal::valueOf)
                        .orElse(BigDecimal.ZERO);

                // 存在上一条最新记录
                if (ObjectUtil.isNotNull(latestOne)) {
                    // 扣除剩余月份
                    createReqVO.setRemainingMonths(latestOne.getRemainingMonths() - 1);
                    createReqVO.setUsageMonth(latestOne.getUsageMonth() + 1);

                    // 需要扣除的金额
                    BigDecimal deductResidualValue = recordDO.getTotal();
                    BigDecimal lastValue = Optional.ofNullable(latestOne.getResidualValue()).orElse(BigDecimal.ZERO);
                    if (lastValue.subtract(deductResidualValue).compareTo(accountDO.getLowerSalvageValue()) > 0) {
                        // 残值足够 + 扣减月份足够，则扣减
                        if (latestOne.getRemainingMonths() > 0) {
                            createReqVO.setLatestValue(lastValue);
                            createReqVO.setResidualValue(lastValue.subtract(deductResidualValue));
                        } else {
                            createReqVO.setRemainingMonths(0);
                        }
                    } else {
                        // 不够扣减
                        if (latestOne.getRemainingMonths() > 0) {
                            createReqVO.setLatestValue(lastValue);
                            createReqVO.setResidualValue(accountDO.getLowerSalvageValue());
                            createReqVO.setDepreciationValue(createReqVO.getLatestValue().subtract(createReqVO.getResidualValue()));
                        } else {
                            createReqVO.setRemainingMonths(latestOne.getRemainingMonths());
                            createReqVO.setResidualValue(latestOne.getResidualValue());
                            createReqVO.setDepreciationValue(latestOne.getDepreciationValue());
                        }
                    }
                } else {
                    // 扣除剩余月份
                    createReqVO.setLatestValue(originalValue);
                    if (latestOne.getRemainingMonths() > 0) {
                        createReqVO.setRemainingMonths(accountDO.getAmortizationTime() - 1);
                        createReqVO.setUsageMonth(1);
                        // 需要扣除的金额
                        BigDecimal deductResidualValue = recordDO.getTotal();
                        BigDecimal lastValue = createReqVO.getLatestValue();
                        if (lastValue.subtract(deductResidualValue).compareTo(accountDO.getLowerSalvageValue()) > 0) {
                            // 足够扣减则进行扣减
                            createReqVO.setResidualValue(lastValue.subtract(deductResidualValue));
                        }
                    } else {
                        // 都不够扣减，直接跳过
                        createReqVO.setRemainingMonths(0);
                        createReqVO.setUsageMonth(1);
                        createReqVO.setResidualValue(accountDO.getLowerSalvageValue());
                        createReqVO.setDepreciationValue(BigDecimal.ZERO);
                    }
                }

                createReqVO.setCode(recordDO.getId());
                createReqVO.setAccountId(accountDO.getId());
                createReqVO.setAccountCode(accountDO.getPropertyCode());
                createReqVO.setAccountName(accountDO.getPropertyName());
                createReqVO.setAccountCategoryId(accountDO.getPropertyTypeId());
                createReqVO.setAccountCategoryName(accountDO.getPropertyName());
                createReqVO.setDeptId(String.valueOf(accountDO.getUserDeptId()));
                createReqVO.setDeptName(accountDO.getUserDeptName());
                createReqVO.setType(1);
                createReqVO.setSpaceId(accountDO.getSpaceId());
                createReqVO.setSpaceName(accountDO.getSpaceName());

                // 处置记录的折扣率为空
                createReqVO.setRate(null);

                if (ObjectUtil.isNotNull(configDO)) {
                    createReqVO.setBrand(configDO.getBrand());
                    createReqVO.setSpecificationModel(configDO.getSpecificationModel());
                }

                // 最小残值、折旧额、残值、
                createReqVO.setLowerValue(accountDO.getLowerSalvageValue());
                createReqVO.setDepreciationValue(recordDO.getTotal());
                createReqVO.setDepreciationTime(LocalDateTimeUtils.now());
                // 原总价值
                Optional.ofNullable(accountDO.getOriginalValue())
                        .filter(StrUtil::isNotBlank)
                        .map(Double::parseDouble)
                        .map(BigDecimal::valueOf)
                        .ifPresent(createReqVO::setOriginalValue);
                // 插入新数据
                depreciationDetailService.createDepreciationDetail(createReqVO);
            }
        } else {
            throw exception("暂不支持类型" + payload.getClass());
        }
    }

}
