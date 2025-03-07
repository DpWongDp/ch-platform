package com.sn.platform.module.building.service.depreciationrecord;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationdetail.DepreciationDetailDO;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import com.sn.platform.module.building.dal.mysql.depreciationrecord.DepreciationRecordMapper;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.building.event.DepreciationDetailCreateEvent;
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.building.service.depreciationdetail.DepreciationDetailService;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.CollectionUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.DEPRECIATION_RECORD_NOT_EXISTS;

/**
 * 资产折旧处置记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DepreciationRecordServiceImpl implements DepreciationRecordService {

    @Resource
    private DepreciationRecordMapper depreciationRecordMapper;
    @Resource
    private DepreciationDetailService depreciationDetailService;
    @Resource
    private AccountService accountService;
    @Resource
    private ApplicationEventPublisher eventPublisher;

    @Override
    public String createDepreciationRecord(DepreciationRecordSaveReqVO createReqVO) {
        // 插入
        BigDecimal total = createReqVO.getTotal();
        if (ObjectUtil.isNull(total)) {
            throw exception("处置金额缺失，请重新填写！");
        }
        DepreciationRecordDO depreciationRecord = BeanUtils.toBean(createReqVO, DepreciationRecordDO.class);
        depreciationRecord.setCode(PropertyEnum.CZ.getAttr() + StrUtil.subSufByLength("" + System.currentTimeMillis(), 8));
        // 如果选择的资产原值/最小残值为null则不允许进行处置
        List<AccountRespVO> accountList = getAccountList(depreciationRecord.getAccounts());
        List<String> exceptionList = accountList.stream()
                .filter(account ->
                        ObjectUtil.isNull(account.getOriginalValue())
                        || ObjectUtil.isNull(account.getLowerSalvageValue())
                )
                .map(AccountRespVO::getPropertyName)
                .toList();
        if (CollUtil.isNotEmpty(exceptionList)) {
            throw exception("所选资产存在数据缺漏，异常资产为:[{}]",exceptionList);
        }
        List<String> list = accountList.stream()
                .filter(account -> {
                    //数据处理
                    BigDecimal originalValue = BigDecimal.valueOf(Double.parseDouble(account.getOriginalValue()));
                    BigDecimal lowerSalvageValue = account.getLowerSalvageValue();
                    //查询当前资产的最新一条折旧记录，获取当前残值
                    DepreciationDetailDO latestOne = depreciationDetailService.getOne(
                            Wrappers.<DepreciationDetailDO>lambdaQuery()
                                    .eq(DepreciationDetailDO::getAccountId, account.getId())
                                    .orderBy(true, false, DepreciationDetailDO::getDepreciationTime)
                                    .last("limit 1")
                    );
                    if (ObjectUtil.isNull(latestOne)) {
                        //没有折旧记录
                        //不够扣减
                        return NumberUtil.sub(originalValue, total).compareTo(lowerSalvageValue) < 0;
                    } else {
                        //获取残值
                        BigDecimal residualValue = latestOne.getResidualValue();
                        if (ObjectUtil.isNull(residualValue)) {
                            //没有残值
                            return NumberUtil.sub(originalValue, total).compareTo(lowerSalvageValue) < 0;
                        } else {
                            //有残值
                            return NumberUtil.sub(residualValue, total).compareTo(lowerSalvageValue) < 0;
                        }
                    }
                }).map(AccountRespVO::getPropertyName).toList();
        if (CollUtil.isNotEmpty(list)) {
            throw exception("所选资产当前残值不够扣减，异常资产为:[{}]",list);
        }
        depreciationRecordMapper.insert(depreciationRecord);

        // 审批通过则进行推送事件
        if (depreciationRecord.getStatus() == 1) {
            List<Long> accounts = convertToListByComma(depreciationRecord);
            eventPublisher.publishEvent(DepreciationDetailCreateEvent.of(depreciationRecord, accounts));
        }

        // 返回
        return depreciationRecord.getId();
    }

    @NotNull
    private List<Long> convertToListByComma(DepreciationRecordDO depreciationRecord) {
        return Arrays.stream(depreciationRecord.getAccounts().split(StrUtil.COMMA))
                .filter(StrUtil::isNotBlank)
                .map(Long::parseLong)
                .toList();
    }

    @Override
    public void updateDepreciationRecord(DepreciationRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateDepreciationRecordExists(updateReqVO.getId());
        // 更新
        DepreciationRecordDO updateObj = BeanUtils.toBean(updateReqVO, DepreciationRecordDO.class);
        depreciationRecordMapper.updateById(updateObj);

        // 审批通过则进行推送事件
        if (updateObj.getStatus() == 1) {
            eventPublisher.publishEvent(DepreciationDetailCreateEvent.of(updateObj));
        }
    }

    @Override
    public void deleteDepreciationRecord(String id) {
        // 校验存在
        validateDepreciationRecordExists(id);
        // 删除
        depreciationRecordMapper.deleteById(id);
    }

    private DepreciationRecordDO validateDepreciationRecordExists(String id) {
        var entity = depreciationRecordMapper.selectById(id);
        if (entity == null) {
            throw exception(DEPRECIATION_RECORD_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public DepreciationRecordDO getDepreciationRecord(String id) {
        return depreciationRecordMapper.selectById(id);
    }

    @Override
    public PageResult<DepreciationRecordDO> getDepreciationRecordPage(DepreciationRecordPageReqVO pageReqVO) {
        return depreciationRecordMapper.selectPage(pageReqVO);
    }

    @Override
    public Boolean approveDepreciationRecord(DepreciationRecordSaveReqVO createReqVO) {
        DepreciationRecordDO recordDO = validateDepreciationRecordExists(createReqVO.getId());
        // 状态(0待审批,1审批通过,2审批驳回)
        if (0 != recordDO.getStatus()) {
            throw exception("当前数据不能进行审批");
        }
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        if (loginUserId == null) {
            throw exception("请登录后尝试!");
        }
        if (ObjectUtil.notEqual(loginUserId, recordDO.getApprover())) {
            throw exception("当前用户不是审批人");
        }
        recordDO.setStatus(createReqVO.getStatus());
        recordDO.setApproveTime(LocalDateTimeUtils.now());
        recordDO.setApproveRemarks(createReqVO.getApproveRemarks());
        depreciationRecordMapper.updateById(recordDO);

        // 审批通过则进行推送事件
        if (recordDO.getStatus() == 1) {
            eventPublisher.publishEvent(DepreciationDetailCreateEvent.of(recordDO));
        }
        return true;
    }

    @Override
    public List<AccountRespVO> getAccountsByRecordCode(String code) {
        if (StrUtil.isEmpty(code)) {
            throw exception("外键编码不能为空");
        }
        List<DepreciationDetailDO> detailDOList = depreciationDetailService.list(
                Wrappers.<DepreciationDetailDO>lambdaQuery()
                        .eq(DepreciationDetailDO::getCode, code)
        );
        if (CollectionUtils.isEmpty(detailDOList)) {
            return List.of();
        }
        return detailDOList.stream()
                .mapToLong(DepreciationDetailDO::getAccountId)
                .mapToObj(id -> accountService.getAccount(id))
                .map(account -> BeanUtils.toBean(account, AccountRespVO.class))
                .toList();
    }

    @Override
    public List<AccountRespVO> getAccountList(String accounts) {
        if (StrUtil.isBlank(accounts)) {
            return List.of();
        }
        List<String> ids = StrUtil.split(accounts, StrUtil.COMMA, true, true);
        if (CollUtil.isEmpty(ids)) {
            return List.of();
        }
        return ids.stream()
                .map(Long::parseLong)
                .map(accountService::getAccountRespVO)
                .toList();
    }

    @Override
    public List<DepreciationRecordDO> getAllDepreciationRecordList(DepreciationRecordPageReqVO pageReqVO) {
        return depreciationRecordMapper.selectAllList(pageReqVO);
    }

}