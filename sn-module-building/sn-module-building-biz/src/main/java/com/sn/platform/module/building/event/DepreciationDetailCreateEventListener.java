package com.sn.platform.module.building.event;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.NumberUtil;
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
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.depreciationscheme.DepreciationSchemeTypeEnums;
import com.sn.platform.module.building.service.depreciationdetail.DepreciationDetailService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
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
            // 1、折旧方案
            Integer schemeType = scheme.getFirstTimeDepreciation();
            String category = scheme.getCategoryCode();
            String[] categoryArr = category.split(StrUtil.COMMA);
            if (ArrayUtil.isEmpty(categoryArr)) {
                log.error("[createDetailEventListener] 创建折旧明细数据失败, 折旧方案(ID=[{}])为空", scheme.getId());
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
                //遍历资产品类
                Long cateId = configDO.getId();
                //报废报丢的资产不做折旧
                List<Integer> ignoreStatusList = List.of(DictTypeConstants.BF_STATUS, DictTypeConstants.BD_STATUS);
                //1.1 根据资产品类查询资产集合
                List<AccountDO> accountDOList = accountMapper.selectList(
                        Wrappers.<AccountDO>lambdaQuery()
                                .eq(AccountDO::getPropertyTypeId, cateId)
                                .notIn(AccountDO::getStatus, ignoreStatusList));
                if (CollectionUtil.isEmpty(accountDOList)) {
                    continue;
                }
                //1.2 资产过滤
                //过滤规则1: 原值或残值或采购时间或摊销时间为null的资产不进行折旧
                //过滤规则2: 采购时间+摊销时间超过了当前时间的资产不进行折旧
                LocalDateTime now = LocalDateTime.now();
                accountDOList = accountDOList.stream()
                        .filter(accountDO -> {
                            if (ObjectUtil.hasEmpty(
                                    accountDO.getOriginalValue(), accountDO.getLowerSalvageValue(),
                                    accountDO.getAmortizationTime(), accountDO.getPurchaseTime())) {
                                return false;
                            }
                            LocalDateTime purchaseTime = accountDO.getPurchaseTime();
                            LocalDateTime endTime = purchaseTime.plusMonths(accountDO.getAmortizationTime());
                            return endTime.isAfter(now);
                        }).toList();
                if (CollectionUtil.isEmpty(accountDOList)) {
                    continue;
                }
                // 1.3 资产处理 -> 折旧记录
                for (AccountDO accountDO : accountDOList) {
                    //1.3.1 获取最新一条明细记录
                    DepreciationDetailDO latestOne = depreciationDetailService.getOne(
                            Wrappers.<DepreciationDetailDO>lambdaQuery()
                                    .eq(DepreciationDetailDO::getAccountId, accountDO.getId())
                                    .orderBy(true, false, DepreciationDetailDO::getDepreciationTime)
                                    .last("limit 1")
                    );
                    //1.3.2 分情况进行数据处理
                    DepreciationDetailSaveReqVO createReqVO = new DepreciationDetailSaveReqVO();
                    //原总值
                    createReqVO.setOriginalValue(BigDecimal.valueOf(Double.parseDouble(accountDO.getOriginalValue())));
                    if (ObjectUtil.isNotNull(latestOne)) {
                        //1.3.2.1 存在上一条最新记录
                        if (ObjectUtil.isAllNotEmpty(latestOne.getRemainingMonths(),latestOne.getUsageMonth())){
                            // 上一条记录的剩余月份和已使用时长不为空
                            // 如果上一条记录的剩余月份为0，则不进行折旧
                            if (0 == latestOne.getRemainingMonths()) {
                                continue;
                            }
                            // 扣除剩余月份
                            createReqVO.setRemainingMonths(latestOne.getRemainingMonths() - 1);
                            // 已使用时长(月)
                            createReqVO.setUsageMonth(latestOne.getUsageMonth() + 1);
                        }else{
                            // 上一条记录无月份信息，需要初始化
                            // 使用月份 = 1
                            createReqVO.setUsageMonth(1);
                            // 剩余月份
                            // 采购当月折旧的剩余月份 = 摊销时间(月) - (当前月份 - 采购月份) -1
                            // 采购次月折旧的剩余月份 = 摊销时间(月) - (当前月份 - 采购月份)
                            int purchaseMonth = accountDO.getPurchaseTime().getMonthValue();
                            int nowMonth = now.getMonthValue();
                            if (DepreciationSchemeTypeEnums.CURRENT_MONTH.getCode().equals(schemeType)){
                                createReqVO.setRemainingMonths(
                                        accountDO.getAmortizationTime() - (nowMonth - purchaseMonth) - 1
                                );
                            }else if (DepreciationSchemeTypeEnums.NEXT_MONTH.getCode().equals(schemeType)){
                                createReqVO.setRemainingMonths(
                                        accountDO.getAmortizationTime() - (nowMonth - purchaseMonth)
                                );
                            }
                        }
                        // 上次残值
                        BigDecimal lastValue = latestOne.getResidualValue();
                        createReqVO.setLatestValue(lastValue);
                        // 计算折旧率 >= 0 的残值
                        if (BigDecimal.ZERO.compareTo(scheme.getRate()) <= 0) {
                            // 比较最低残值
                            //折旧额
                            BigDecimal deductResidualValue = lastValue.multiply(scheme.getRate())
                                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                            //本次折旧后的残值
                            BigDecimal currentResidualValue = lastValue.subtract(deductResidualValue);
                            if (currentResidualValue.compareTo(accountDO.getLowerSalvageValue()) > 0) {
                                //当前残值大于最小残值
                                createReqVO.setResidualValue(currentResidualValue);
                                createReqVO.setRate(scheme.getRate());
                                createReqVO.setDepreciationValue(deductResidualValue);
                            } else {
                                // 当前残值小于最小残值, 则当前残值 = 资产最小残值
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
                        //1.3.2.2 当前数据没有进行过创建记录
                        // 上一期残值 = 原总值
                        createReqVO.setLatestValue(BigDecimal.valueOf(Double.parseDouble(accountDO.getOriginalValue())));
                        // 使用月份 = 1
                        createReqVO.setUsageMonth(1);
                        // 剩余月份
                        // 采购当月折旧的剩余月份 = 摊销时间(月) - (当前月份 - 采购月份) -1
                        // 采购次月折旧的剩余月份 = 摊销时间(月) - (当前月份 - 采购月份)
                        int purchaseMonth = accountDO.getPurchaseTime().getMonthValue();
                        int nowMonth = now.getMonthValue();
                        if (DepreciationSchemeTypeEnums.CURRENT_MONTH.getCode().equals(schemeType)){
                            createReqVO.setRemainingMonths(
                                    accountDO.getAmortizationTime() - (nowMonth - purchaseMonth) - 1
                            );
                        }else if (DepreciationSchemeTypeEnums.NEXT_MONTH.getCode().equals(schemeType)){
                            createReqVO.setRemainingMonths(
                                    accountDO.getAmortizationTime() - (nowMonth - purchaseMonth)
                            );
                        }
                        // 判断残值
                        BigDecimal lastValue = createReqVO.getLatestValue();
                        // 计算折旧率 >= 0 的残值
                        if (BigDecimal.ZERO.compareTo(scheme.getRate()) <= 0) {
                            // 比较最低残值
                            // 折旧额
                            BigDecimal deductResidualValue = lastValue.multiply(scheme.getRate())
                                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                            // 当前残值
                            BigDecimal currentResidualValue = lastValue.subtract(deductResidualValue);
                            if (currentResidualValue.compareTo(accountDO.getLowerSalvageValue()) > 0) {
                                createReqVO.setResidualValue(currentResidualValue);
                                createReqVO.setRate(scheme.getRate());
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
                    }

                    //1.3.3 通用数据构建
                    createReqVO.setCode(scheme.getId());
                    createReqVO.setAccountId(accountDO.getId());
                    createReqVO.setAccountCode(accountDO.getPropertyCode());
                    createReqVO.setAccountName(accountDO.getPropertyName());
                    createReqVO.setAccountCategoryId(accountDO.getPropertyTypeId());
                    createReqVO.setAccountCategoryName(configDO.getRcategoryName());
                    createReqVO.setDeptId(String.valueOf(accountDO.getUserDeptId()));
                    createReqVO.setDeptName(accountDO.getUserDeptName());
                    createReqVO.setType(0);
                    createReqVO.setSpaceId(accountDO.getSpaceId());
                    createReqVO.setSpaceName(accountDO.getSpaceName());
                    createReqVO.setBrand(configDO.getBrand());
                    createReqVO.setSpecificationModel(configDO.getSpecificationModel());
                    createReqVO.setRate(scheme.getRate());

                    // 最小残值
                    createReqVO.setLowerValue(accountDO.getLowerSalvageValue());
                    // 折旧时间
                    createReqVO.setDepreciationTime(now);

                    //1.3.4 保存
                    depreciationDetailService.createDepreciationDetail(createReqVO);
                }
            }
        } else if (payload instanceof DepreciationRecordDO record) {
            // 2、处置折旧逻辑
            // 2.1 数据初始校验及查询资产列表
            String accounts = record.getAccounts();
            if (StrUtil.isBlank(accounts)) {
                log.error("[createDetailEventListener] 创建折旧明细数据失败, 处置记录(ID=[{}])为空", record.getId());
                throw exception("创建折旧明细失败");
            }
            List<String> ids = StrUtil.split(accounts, StrUtil.COMMA, true, true);
            if (CollUtil.isEmpty(ids)) {
                log.error("[createDetailEventListener] 创建折旧明细数据失败, 处置记录(ID=[{}])为空", ids);
                throw exception("创建折旧明细失败");
            }
            List<AccountDO> accountDOList = accountMapper.selectBatchIds(ids);
            if (CollectionUtil.isEmpty(accountDOList)) {
                log.error("[createDetailEventListener] 创建折旧明细数据失败, 资产列表为空");
                throw exception("非法资产ID列表");
            }
            // 2.2 遍历资产及数据处理
            for (AccountDO accountDO : accountDOList) {
                //2.2.1 获取资产品类信息
                RcategoryConfigDO configDO = rcategoryConfigMapper.selectOne(
                        Wrappers.<RcategoryConfigDO>lambdaQuery()
                                .eq(RcategoryConfigDO::getId, accountDO.getPropertyTypeId())
                                .eq(RcategoryConfigDO::getStatus, 1)
                );

                DepreciationDetailSaveReqVO createReqVO = new DepreciationDetailSaveReqVO();
                //2.2.2 获取最新一条明细记录
                DepreciationDetailDO latestOne = depreciationDetailService.getOne(
                        Wrappers.<DepreciationDetailDO>lambdaQuery()
                                .eq(DepreciationDetailDO::getAccountId, accountDO.getId())
                                .orderByDesc(DepreciationDetailDO::getDepreciationTime)
                                .last("limit 1")
                );
                // 资产原总值
                BigDecimal originalValue = Optional.ofNullable(accountDO.getOriginalValue()).filter(StrUtil::isNotBlank)
                        .map(Double::parseDouble)
                        .map(BigDecimal::valueOf)
                        .orElse(BigDecimal.ZERO);

                // 2.2.3 数据处理
                if (ObjectUtil.isNotNull(latestOne)) {
                    //2.2.3.1 存在上一条记录
                    // 判断是否足够扣减
                    // 需要扣除的金额
                    BigDecimal deductResidualValue = record.getTotal();
                    //上一条记录的残值
                    BigDecimal lastValue = latestOne.getResidualValue();
                    if (lastValue.subtract(deductResidualValue).compareTo(accountDO.getLowerSalvageValue()) > 0) {
                        // 残值足够，则扣减
                        createReqVO.setLatestValue(lastValue);
                        createReqVO.setResidualValue(lastValue.subtract(deductResidualValue));
                        createReqVO.setDepreciationValue(record.getTotal());
                    } else {
                        // 不够扣减,则扣到最小残值
                        createReqVO.setLatestValue(lastValue);
                        createReqVO.setResidualValue(accountDO.getLowerSalvageValue());
                        createReqVO.setDepreciationValue(NumberUtil.sub(lastValue,accountDO.getLowerSalvageValue()));
                    }
                    //处置折旧不需要扣除月份
                    createReqVO.setRemainingMonths(latestOne.getRemainingMonths());
                    createReqVO.setUsageMonth(latestOne.getUsageMonth());
                } else {
                    // 2.2.3.2 没有折旧记录数据
                    // 判断是否足够扣减
                    // 需要扣除的金额
                    BigDecimal deductResidualValue = record.getTotal();
                    // 原总值
                    if (originalValue.subtract(deductResidualValue).compareTo(accountDO.getLowerSalvageValue()) > 0) {
                        // 残值足够，则扣减
                        createReqVO.setLatestValue(originalValue);
                        createReqVO.setResidualValue(originalValue.subtract(deductResidualValue));
                        createReqVO.setDepreciationValue(record.getTotal());
                    } else {
                        // 不够扣减,则扣到最小残值
                        createReqVO.setLatestValue(originalValue);
                        createReqVO.setResidualValue(accountDO.getLowerSalvageValue());
                        createReqVO.setDepreciationValue(NumberUtil.sub(originalValue,accountDO.getLowerSalvageValue()));
                    }
                    // 第一条记录为处置记录时，已使用时长和剩余使用时长置空
                    createReqVO.setRemainingMonths(null);
                    createReqVO.setUsageMonth(null);
                }

                // 2.2.4 通用数据构建
                createReqVO.setCode(record.getCode());
                createReqVO.setAccountId(accountDO.getId());
                createReqVO.setAccountCode(accountDO.getPropertyCode());
                createReqVO.setAccountName(accountDO.getPropertyName());
                createReqVO.setAccountCategoryId(accountDO.getPropertyTypeId());
                createReqVO.setDeptId(String.valueOf(accountDO.getUserDeptId()));
                createReqVO.setDeptName(accountDO.getUserDeptName());
                createReqVO.setType(1);
                createReqVO.setSpaceId(accountDO.getSpaceId());
                createReqVO.setSpaceName(accountDO.getSpaceName());

                if (ObjectUtil.isNotNull(configDO)) {
                    createReqVO.setAccountCategoryName(configDO.getRcategoryName());
                    createReqVO.setBrand(configDO.getBrand());
                    createReqVO.setSpecificationModel(configDO.getSpecificationModel());
                }

                // 月折旧率、最小残值、折旧额、折旧时间、原总价值
                // 处置记录不需要设置月折扣率
                createReqVO.setRate(null);
                createReqVO.setLowerValue(accountDO.getLowerSalvageValue());
                createReqVO.setDepreciationTime(LocalDateTimeUtils.now());
                createReqVO.setOriginalValue(originalValue);

                // 2.2.5 保存
                depreciationDetailService.createDepreciationDetail(createReqVO);
            }
        } else {
            throw exception("暂不支持类型" + payload.getClass());
        }
    }

}
