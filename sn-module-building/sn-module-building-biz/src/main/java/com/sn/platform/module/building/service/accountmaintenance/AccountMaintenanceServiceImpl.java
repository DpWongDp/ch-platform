package com.sn.platform.module.building.service.accountmaintenance;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenancePageReqVO;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenanceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.accountmaintenance.AccountMaintenanceDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.accountmaintenance.AccountMaintenanceMapper;
import com.sn.platform.module.building.enums.account.AccountMaintenanceStatusEnum;
import com.sn.platform.module.building.enums.account.AccountStatusEnum;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;

/**
 * 资产维保 Service 实现类
 *
 * @author 超级管理员
 */
@Slf4j
@Service
@Validated
public class AccountMaintenanceServiceImpl extends ServiceImpl<AccountMaintenanceMapper, AccountMaintenanceDO>
        implements AccountMaintenanceService {

    private final AccountMaintenanceMapper accountMaintenanceMapper;
    private final AdminUserApi adminUserApi;
    private final AccountMapper accountMapper;

    public AccountMaintenanceServiceImpl(AccountMaintenanceMapper accountMaintenanceMapper, AdminUserApi adminUserApi,
                                         AccountMapper accountMapper) {
        this.accountMaintenanceMapper = accountMaintenanceMapper;
        this.adminUserApi = adminUserApi;
        this.accountMapper = accountMapper;
    }


    @Override
    public String createAccountMaintenance(AccountMaintenanceSaveReqVO createReqVO) {
        // 插入
        AccountMaintenanceDO accountMaintenance = BeanUtils.toBean(createReqVO, AccountMaintenanceDO.class);
        if (StrUtil.isBlank(accountMaintenance.getCode())) {
            accountMaintenance.setCode("BX" + StrUtil.subSufByLength(String.valueOf(System.currentTimeMillis()), 8));
        }
        accountMaintenance.setReportTime(LocalDateTimeUtils.now());
        accountMaintenanceMapper.insert(accountMaintenance);

        // 更新资产状态 - 维修中
        AccountDO accountDO = accountMapper.selectById(createReqVO.getAccountId());
        if(ObjUtil.isNotNull(accountDO)){
            accountDO.setStatus(AccountStatusEnum.REPAIR.getValue());
            accountMapper.updateById(accountDO);
        }
        // 返回
        return accountMaintenance.getId();
    }

    @Override
    public void updateAccountMaintenance(AccountMaintenanceSaveReqVO updateReqVO) {
        // 校验存在
        validateAccountMaintenanceExists(updateReqVO.getId());
        // 更新
        AccountMaintenanceDO updateObj = BeanUtils.toBean(updateReqVO, AccountMaintenanceDO.class);
        accountMaintenanceMapper.updateById(updateObj);
    }

    @Override
    public void deleteAccountMaintenance(String id) {
        // 校验存在
        validateAccountMaintenanceExists(id);
        // 删除
        accountMaintenanceMapper.deleteById(id);
    }

    @SuppressWarnings({"all"})
    private AccountMaintenanceDO validateAccountMaintenanceExists(String id) {
        var entity = accountMaintenanceMapper.selectById(id);
        if (entity == null) {
            throw exception(ACCOUNT_MAINTENANCE_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public AccountMaintenanceDO getAccountMaintenance(String id) {
        return accountMaintenanceMapper.selectById(id);
    }

    @Override
    public PageResult<AccountMaintenanceDO> getAccountMaintenancePage(AccountMaintenancePageReqVO pageReqVO) {
        return accountMaintenanceMapper.selectPage(pageReqVO);
    }

    @Override
    public void dispatchAccountMaintenance(AccountMaintenanceSaveReqVO updateReqVO) {
        AccountMaintenanceDO accountMaintenanceDO = accountMaintenanceMapper.selectById(updateReqVO.getId());
        if (ObjUtil.isNull(accountMaintenanceDO)) {
            throw exception(ACCOUNT_MAINTENANCE_NOT_EXISTS);
        }
        if (!NumberUtil.equals(AccountMaintenanceStatusEnum.waiting.getCode(), accountMaintenanceDO.getStatus())) {
            log.warn("[dispatchAccountMaintenance] id: [{}], {}, 状态: [{}]", updateReqVO.getId(),
                    ACCOUNT_MAINTENANCE_OPERATION_UNSUPPORTED.getMsg(), AccountMaintenanceStatusEnum.waiting.getCode());
            throw exception(ACCOUNT_MAINTENANCE_OPERATION_UNSUPPORTED);
        }
        CommonResult<AdminUserRespDTO> maintainer = adminUserApi.getUser(updateReqVO.getMaintainerId());
        if (maintainer.isError()) {
            log.warn("[dispatchAccountMaintenance] user(id:[{}]) not exists", updateReqVO.getMaintainerId());
            throw exception(ACCOUNT_MAINTENANCER_NOT_EXISTS);
        }
        accountMaintenanceDO.setMaintainerId(updateReqVO.getMaintainerId());
        accountMaintenanceDO.setMaintainerName(updateReqVO.getMaintainerName());
        accountMaintenanceDO.setMaintainerMobile(updateReqVO.getMaintainerMobile());
        accountMaintenanceDO.setMaintainerDeptId(updateReqVO.getMaintainerDeptId());
        accountMaintenanceDO.setMaintainerDeptName(updateReqVO.getMaintainerDeptName());
        accountMaintenanceDO.setStatus(AccountMaintenanceStatusEnum.handing.getCode());
        accountMaintenanceMapper.updateById(accountMaintenanceDO);

        // 维修派单资产状态 - 维修中
        AccountDO accountDO = accountMapper.selectById(accountMaintenanceDO.getAccountId());
        if(ObjUtil.isNotNull(accountDO)){
            accountDO.setStatus(AccountStatusEnum.REPAIR.getValue());
            accountMapper.updateById(accountDO);
        }
    }

    @Override
    public void disposeAccountMaintenance(AccountMaintenanceSaveReqVO updateReqVO) {
        AccountMaintenanceDO accountMaintenanceDO = accountMaintenanceMapper.selectById(updateReqVO.getId());
        if (ObjUtil.isNull(accountMaintenanceDO)) {
            throw exception(ACCOUNT_MAINTENANCE_NOT_EXISTS);
        }
        // 处理中和审批驳回才可以提交维修情况
        if (!NumberUtil.equals(AccountMaintenanceStatusEnum.handing.getCode(), accountMaintenanceDO.getStatus())
                && !NumberUtil.equals(AccountMaintenanceStatusEnum.approved_failed.getCode(), accountMaintenanceDO.getStatus())) {
            log.warn("[dispatchAccountMaintenance] id: [{}], {}, 状态: [{}]", updateReqVO.getId(),
                    ACCOUNT_MAINTENANCE_OPERATION_UNSUPPORTED.getMsg(), AccountMaintenanceStatusEnum.handing.getCode());
            throw exception(ACCOUNT_MAINTENANCE_OPERATION_UNSUPPORTED);
        }
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        if (ObjectUtil.isNull(loginUserId)) {
            log.warn("[dispatchAccountMaintenance] 获取登录用户信息失败");
            throw exception("登录信息获取失败");
        }
        if (!NumberUtil.equals(loginUserId, accountMaintenanceDO.getMaintainerId())) {
            log.warn("[dispatchAccountMaintenance] 当前用户不能操作此工单: id = [{}], loginUserId: {}, maintainer: {}",
                    accountMaintenanceDO.getId(), loginUserId, accountMaintenanceDO.getMaintainerId());
            throw exception("您不是处理人！");
        }
        // 审批失败重新提交维修记录
        if (NumberUtil.equals(AccountMaintenanceStatusEnum.approved_failed.getCode(), accountMaintenanceDO.getStatus())) {
            accountMaintenanceDO.setApproveRemarks(StrUtil.EMPTY);
            accountMaintenanceDO.setApproveResult(null);
            accountMaintenanceDO.setApproveTime(null);
        }
        Assert.notBlank(updateReqVO.getResultDescription(), "维修情况描述不能为空");
        Assert.notBlank(updateReqVO.getResultPics(), "维修图片不能为空");
        accountMaintenanceDO.setResultPics(updateReqVO.getResultPics());
        accountMaintenanceDO.setResultDescription(updateReqVO.getResultDescription());
        accountMaintenanceDO.setStatus(AccountMaintenanceStatusEnum.finished.getCode());
        accountMaintenanceMapper.updateById(accountMaintenanceDO);

        // 维修处理资产状态 - 维修中
        AccountDO accountDO = accountMapper.selectById(accountMaintenanceDO.getAccountId());
        if(ObjUtil.isNotNull(accountDO)){
            accountDO.setStatus(AccountStatusEnum.REPAIR.getValue());
            accountMapper.updateById(accountDO);
        }
    }

    @Override
    public void approveAccountMaintenance(AccountMaintenanceSaveReqVO updateReqVO) {
        AccountMaintenanceDO accountMaintenanceDO = accountMaintenanceMapper.selectById(updateReqVO.getId());
        if (ObjUtil.isNull(accountMaintenanceDO)) {
            throw exception(ACCOUNT_MAINTENANCE_NOT_EXISTS);
        }
        if (!NumberUtil.equals(AccountMaintenanceStatusEnum.finished.getCode(), accountMaintenanceDO.getStatus())) {
            log.warn("[dispatchAccountMaintenance] id: [{}], {}, 状态: [{}]", updateReqVO.getId(),
                    ACCOUNT_MAINTENANCE_OPERATION_UNSUPPORTED.getMsg(), AccountMaintenanceStatusEnum.finished.getCode());
            throw exception(ACCOUNT_MAINTENANCE_OPERATION_UNSUPPORTED);
        }
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        if (ObjectUtil.isNull(loginUserId)) {
            log.warn("[dispatchAccountMaintenance] 获取登录用户信息失败");
            throw exception(ACCOUNT_APPROVER_NOT_EXISTS);
        }
        if (!NumberUtil.equals(loginUserId, accountMaintenanceDO.getApprover())) {
            log.warn("[dispatchAccountMaintenance] 当前用户不能操作此工单: id = [{}], loginUserId: {}, maintainer: {}",
                    accountMaintenanceDO.getId(), loginUserId, accountMaintenanceDO.getMaintainerId());
            throw exception("您不是审批人！");
        }

        accountMaintenanceDO.setApproveRemarks(updateReqVO.getApproveRemarks());
        if (NumberUtil.equals(AccountMaintenanceStatusEnum.approved_success.getCode(), updateReqVO.getStatus())) {
            // 审批通过
            accountMaintenanceDO.setApproveResult(1);
            accountMaintenanceDO.setStatus(AccountMaintenanceStatusEnum.approved_success.getCode());
            // 维修处理资产状态 - 闲置中
            AccountDO accountDO = accountMapper.selectById(accountMaintenanceDO.getAccountId());
            if(ObjUtil.isNotNull(accountDO)){
                accountDO.setStatus(AccountStatusEnum.UNUSED.getValue());
                accountMapper.updateById(accountDO);
            }
        } else if (NumberUtil.equals(AccountMaintenanceStatusEnum.approved_failed.getCode(), updateReqVO.getStatus())) {
            accountMaintenanceDO.setApproveResult(0);
            accountMaintenanceDO.setStatus(AccountMaintenanceStatusEnum.approved_failed.getCode());
        } else {
            throw exception("未知状态类型");
        }
        accountMaintenanceDO.setApproveTime(LocalDateTimeUtils.now());
        accountMaintenanceMapper.updateById(accountMaintenanceDO);
    }

    @Override
    public List<AccountMaintenanceDO> getAllAccountMaintenanceList(AccountMaintenancePageReqVO pageReqVO) {
        return accountMaintenanceMapper.selectAllList(pageReqVO);
    }

}