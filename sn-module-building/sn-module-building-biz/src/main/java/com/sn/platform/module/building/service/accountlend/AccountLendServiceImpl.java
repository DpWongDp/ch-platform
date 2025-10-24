package com.sn.platform.module.building.service.accountlend;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.*;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendPageReqVO;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.accountlend.AccountLendDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.accountlend.AccountLendMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.building.service.rfidconfig.RfidConfigService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.DictTypeConstants.*;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.ACCOUNT_LEND_NOT_EXISTS;

/**
 * 资产借调 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class AccountLendServiceImpl extends ServiceImpl<AccountLendMapper, AccountLendDO> implements AccountLendService {

    @Resource
    private AccountLendMapper accountLendMapper;
    @Resource
    private AccountMapper accountMapper;
    @Resource
    private StoreResourceMapper storeResourceMapper;
    @Resource
    private RfidConfigService rfidConfigService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createAccountLend(AccountLendSaveReqVO createReqVO) {
        // 1、新增借调单
        AccountLendDO accountLend = BeanUtils.toBean(createReqVO, AccountLendDO.class);
        if (StrUtil.isBlank(accountLend.getCode())) {
            accountLend.setCode("JD" + StrUtil.subSufByLength(IdUtil.getSnowflakeNextIdStr(), 8));
        }
        List<AccountRespVO> accountList = createReqVO.getAccountList();
        String accountIds = accountList.stream().map(AccountRespVO::getId).map(String::valueOf).collect(Collectors.joining(","));
        accountLend.setAccounts(accountIds);
        accountLend.setStatus(0);
        accountLendMapper.insert(accountLend);

        //2、资产处理
        if (CollectionUtil.isNotEmpty(accountList)) {
            accountList.forEach(item -> {
                AccountDO account = accountMapper.selectById(item.getId());
                if (ObjectUtil.isNotNull(account)) {
                    //2.1 新增中间表 资产轨迹不展示
                    StoreResourceDO storeResource = StoreResourceDO.builder()
                            .useNumber(accountLend.getCode())
                            .propertyId(account.getId())
                            .type(PropertyEnum.JD.getDescribe())
                            .locationId(account.getSpaceId())
                            .locationName(account.getSpaceName())
                            .spaceId(Long.valueOf(item.getNewSpaceId()))
                            .spaceName(item.getNewSpaceName())
                            .isDisplay(DictTypeConstants.IS_NO_DISPLAYED).build();
                    storeResource.setCreateTime(accountLend.getRegistrationTime());
                    if (ObjectUtil.isNotEmpty(account.getRfidId())) {
                        RfidConfigDO rfidConfig = rfidConfigService.getRfidConfig(account.getRfidId());
                        storeResource.setRfidCode(rfidConfig.getRfidCode());
                    }
                    storeResourceMapper.insert(storeResource);
                    //2.2 资产当前流程更新为 借调(审批中)
                    account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_LEND_PENDING);
                    account.setNewSpaceName(item.getNewSpaceName());
                    if (ObjectUtil.isNotNull(item.getNewSpaceId())) {
                        account.setNewSpaceId(Long.valueOf(item.getNewSpaceId()));
                    }
                    accountMapper.updateById(account);
                }
            });
        }

        // 返回
        return accountLend.getId();
    }

    @Override
    public void updateAccountLend(AccountLendSaveReqVO updateReqVO) {
        // 校验存在
        validateAccountLendExists(updateReqVO.getId());
        // 更新
        AccountLendDO updateObj = BeanUtils.toBean(updateReqVO, AccountLendDO.class);
        accountLendMapper.updateById(updateObj);
        //2、资产处理
        List<AccountRespVO> accountList = updateReqVO.getAccountList();
        accountList.forEach(item -> {
            AccountDO accountDO = accountMapper.selectById(item.getId());
            //更新借出位置ID与借出位置
            if (ObjectUtil.isNotNull(item.getNewSpaceId())) {
                accountDO.setNewSpaceId(Long.valueOf(item.getNewSpaceId()));
            }
            accountDO.setNewSpaceName(item.getNewSpaceName());
            accountMapper.updateById(accountDO);
        });

    }

    @Override
    public void deleteAccountLend(String id) {
        // 校验存在
        validateAccountLendExists(id);
        // 删除
        accountLendMapper.deleteById(id);
    }

    private AccountLendDO validateAccountLendExists(String id) {
        var entity = accountLendMapper.selectById(id);
        if (entity == null) {
            throw exception(ACCOUNT_LEND_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public AccountLendDO getAccountLend(String id) {
        return accountLendMapper.selectById(id);
    }

    @Override
    public PageResult<AccountLendDO> getAccountLendPage(AccountLendPageReqVO pageReqVO) {
        return accountLendMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approveAccountLend(AccountLendSaveReqVO updateReqVO) {
        AccountLendDO accountLendDO = validateAccountLendExists(updateReqVO.getId());
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        if (!NumberUtil.equals(loginUserId, accountLendDO.getAuditor())) {
            throw exception("您不是审批人");
        }
        // 更新
        AccountLendDO updateObj = BeanUtils.toBean(updateReqVO, AccountLendDO.class);
        updateObj.setApproveTime(LocalDateTime.now());
        accountLendMapper.updateById(updateObj);
        // 资产处理
        List<AccountDO> accountList = getAccountList(updateReqVO.getAccounts());
        if (CollectionUtil.isNotEmpty(accountList)) {
            accountList.forEach(account -> {
                // 根据审批情况更新
                if (DictTypeConstants.ORDER_REJECT_STATUS.equals(updateReqVO.getStatus())) {
                    //审批驳回 资产当前流程改为null
                    account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_NULL);
                    accountMapper.updateById(account);
                }else if (ORDER_APPROVE_STATUS.equals(updateReqVO.getStatus())) {
                    //审批通过 资产当前流程改为 借调(待借调)  资产轨迹改为展示
                    account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_LEND_PROCEEDING);
                    accountMapper.updateById(account);
                    //更新资产轨迹为展示
                    StoreResourceDO storeResourceDO = StoreResourceDO.builder().isDisplay(DictTypeConstants.IS_YES_DISPLAYED).build();
                    storeResourceMapper.update(storeResourceDO, new LambdaUpdateWrapper<StoreResourceDO>()
                            .eq(StoreResourceDO::getUseNumber, updateReqVO.getCode())
                            .eq(StoreResourceDO::getPropertyId, account.getId()));
                }
            });
        }
    }

    @Override
    public List<AccountLendDO> getAllAccountLendList(AccountLendPageReqVO pageReqVO) {
        return accountLendMapper.selectAllList(pageReqVO);
    }

    @Override
    public List<AccountDO> getAccountList(String accounts) {
        if (StrUtil.isNotBlank(accounts)) {
            List<String> accountIds = StrUtil.split(accounts, StrUtil.COMMA, true, true);
            if (CollectionUtil.isEmpty(accountIds)) {
                return List.of();
            }
            List<Long> ids = accountIds.stream().mapToLong(Long::parseLong).boxed().toList();
            if (CollectionUtil.isEmpty(ids)) {
                return List.of();
            }
            return ids.stream().map(accountMapper::selectById).toList();
        }
        return List.of();
    }

    @Override
    public PageResult<AccountLendDO> selectPageWithoutBack(AccountLendPageReqVO reqVO) {
        if (reqVO.getStatus() != null && DictTypeConstants.ORDER_APPROVE_STATUS.equals(reqVO.getStatus())) {
            IPage<AccountLendPageReqVO> iPage = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
            IPage<AccountLendDO> accountLendDOIPage = accountLendMapper.selectPageWithoutBack(iPage, reqVO);
            return new PageResult<>(accountLendDOIPage.getRecords(), accountLendDOIPage.getTotal());
        }

        List<AccountLendDO> accountLendDOS = accountLendMapper.selectListWithoutBack(reqVO);
        List<AccountLendDO> accountLendDOI = accountLendDOS
                .stream().filter(al -> {
                    if (al.getAccounts() == null || al.getAccounts().isEmpty()) {
                        return false; // 如果没有accounts，则保留
                    }
                    Object[] accountArray = Arrays.stream(al.getAccounts().split(","))
                            .map(Long::parseLong).toArray();
                    LambdaUpdateWrapper<AccountDO> lqw = new LambdaUpdateWrapper<AccountDO>()
                            .in(AccountDO::getId, accountArray)
                            .eq(AccountDO::getStatus, PROPERTY_USE_INSTALL_STATUS)
                            .eq(AccountDO::getExecuteStatus, PROPERTY_USE_LEAVE_STATUS);
                    Long accounts = accountMapper.selectCount(lqw);;
                    return  accounts > 0;
                }).toList();
        // 手动分页
        int pageSize = reqVO.getPageSize();
        int pageNo = reqVO.getPageNo();
        int total = accountLendDOI.size();
        int start = (pageNo - 1) * pageSize;
        if (start >= total) {
            return new PageResult<>(Collections.emptyList(), (long) total);
        }
        int end = Math.min(start + pageSize, total);
        List<AccountLendDO> pageList = accountLendDOI.subList(start, end);

        return new PageResult<>(pageList, (long) total);}
}