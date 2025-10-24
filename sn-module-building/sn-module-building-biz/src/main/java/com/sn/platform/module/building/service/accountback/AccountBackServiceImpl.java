package com.sn.platform.module.building.service.accountback;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackPageReqVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.accountback.AccountBackDO;
import com.sn.platform.module.building.dal.dataobject.accountlend.AccountLendDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.accountback.AccountBackMapper;
import com.sn.platform.module.building.dal.mysql.accountlend.AccountLendMapper;
import com.sn.platform.module.building.dal.mysql.storeconfig.StoreConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.building.service.accountlend.AccountLendService;
import com.sn.platform.module.building.service.rfidconfig.RfidConfigService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.ACCOUNT_BACK_NOT_EXISTS;

/**
 * 资产归还 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class AccountBackServiceImpl extends ServiceImpl<AccountBackMapper, AccountBackDO> implements AccountBackService {

    @Resource
    private AccountMapper accountMapper;
    @Resource
    private AccountBackMapper accountBackMapper;
    @Resource
    private AccountLendMapper accountLendMapper;
    @Resource
    private AccountLendService accountLendService;
    @Resource
    private StoreResourceMapper storeResourceMapper;
    @Resource
    private RfidConfigService rfidConfigService;
    @Resource
    private StoreConfigMapper storeConfigMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createAccountBack(AccountBackSaveReqVO createReqVO) {
        // 1、新增资产归还记录
        AccountBackDO accountBack = BeanUtils.toBean(createReqVO, AccountBackDO.class);
        if (StrUtil.isBlank(accountBack.getCode())) {
            accountBack.setCode(PropertyEnum.GH.getAttr() + StrUtil.subSufByLength(IdUtil.getSnowflakeNextIdStr(), 8));
        }
        accountBack.setReturnCount((long) createReqVO.getAccountList().size());
        accountBackMapper.insert(accountBack);

        // 2、资产处理
        // 2.1 根据借调单查询资产信息
        if (StrUtil.isBlank(createReqVO.getLendId())){
            return accountBack.getId();
        }
        AccountLendDO accountLend = accountLendMapper.selectById(createReqVO.getLendId());
        if (ObjectUtil.isNull(accountLend)){
            return accountBack.getId();
        }
        List<AccountRespVO> accountList = createReqVO.getAccountList();
        if (CollUtil.isNotEmpty(accountList)){
            accountList.forEach(item -> {
                AccountDO account = accountMapper.selectById(item.getId());
                if (ObjectUtil.isNotNull(account)) {
                    //2.2 新增资产轨迹，是否展示字段更新为是
                    StoreResourceDO storeResource = StoreResourceDO.builder()
                            .useNumber(accountBack.getCode())
                            .propertyId(account.getId())
                            .type(PropertyEnum.GH.getDescribe())
                            .spaceId(Long.valueOf(item.getNewSpaceId()))
                            .spaceName(item.getNewSpaceName())
                            .isDisplay(DictTypeConstants.IS_YES_DISPLAYED).build();
                    if (ObjectUtil.isNotEmpty(account.getRfidId())) {
                        RfidConfigDO rfidConfig = rfidConfigService.getRfidConfig(account.getRfidId());
                        storeResource.setRfidCode(rfidConfig.getRfidCode());
                    }
                    StoreConfigDO storeConfigDO = storeConfigMapper.selectById(item.getNewSpaceId());
                    if (ObjectUtil.isNotEmpty(storeConfigDO)) {
                        //位置信息更新为仓库位置
                        account.setSpaceId(storeConfigDO.getLocationId());
                        account.setSpaceName(storeConfigDO.getLocationName());
                        storeResource.setLocationId(storeConfigDO.getLocationId());
                        storeResource.setLocationName(storeConfigDO.getLocationName());
                    }
                    storeResourceMapper.insert(storeResource);
                    //2.3 资产是否在仓库更新为【是】 资产状态改为【闲置中】
                    account.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_YES_STATUS);
                    account.setStatus(DictTypeConstants.PROPERTY_USE_IN_STATUS);
                    //2.3 资产仓库信息更新，位置更新为仓库所在位置
                    //仓库信息更新
                    if (ObjectUtil.isNotNull(item.getNewSpaceId())) {
                        account.setStorehouseId(Long.valueOf(item.getNewSpaceId()));
                        account.setSpaceId(Long.valueOf(item.getNewSpaceId()));

                    }
                    account.setNewSpaceId(Long.valueOf(item.getNewSpaceId()));
                    account.setNewSpaceName(item.getNewSpaceName());
                    account.setStorehouseName(item.getNewSpaceName());
                    accountMapper.updateById(account);
                }
            });
        }
        // 返回
        return accountBack.getId();
    }

    @Override
    public void updateAccountBack(AccountBackSaveReqVO updateReqVO) {
        // 校验存在
        validateAccountBackExists(updateReqVO.getId());
        // 更新
        AccountBackDO updateObj = BeanUtils.toBean(updateReqVO, AccountBackDO.class);
        accountBackMapper.updateById(updateObj);
    }

    @Override
    public void deleteAccountBack(String id) {
        // 校验存在
        validateAccountBackExists(id);
        // 删除
        accountBackMapper.deleteById(id);
    }

    @SuppressWarnings("all")
    private AccountBackDO validateAccountBackExists(String id) {
        var entity = accountBackMapper.selectById(id);
        if (entity == null) {
            throw exception(ACCOUNT_BACK_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public AccountBackDO getAccountBack(String id) {
        AccountBackDO accountBackDO = accountBackMapper.selectById(id);
        AccountLendDO accountLend = accountLendService.getAccountLend(accountBackDO.getLendId());
        if (ObjectUtil.isNotNull(accountLend)) {
            accountBackDO.setLendCode(accountLend.getCode());
        }
        return accountBackDO;
    }

    @Override
    public PageResult<AccountBackDO> getAccountBackPage(AccountBackPageReqVO pageReqVO) {
        return accountBackMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AccountRespVO> getAccountListByLendId(String lendId) {
        AccountLendDO accountLendDO = accountLendMapper.selectById(lendId);
        if (ObjectUtil.isNull(accountLendDO)) {
            return List.of();
        }
        String accounts = accountLendDO.getAccounts();
        List<String> accountIds = StrUtil.split(accounts, StrUtil.COMMA, true, true);
        if (CollUtil.isEmpty(accountIds)) {
            return List.of();
        }
        return accountIds.stream()
                .map(Long::parseLong)
                .map(id -> accountMapper.selectAccountRespVO(id))
                .toList();
    }

    @Override
    public List<AccountBackDO> getAllAccountBackList(AccountBackPageReqVO pageReqVO) {
        return accountBackMapper.selectAllList(pageReqVO);
    }

}