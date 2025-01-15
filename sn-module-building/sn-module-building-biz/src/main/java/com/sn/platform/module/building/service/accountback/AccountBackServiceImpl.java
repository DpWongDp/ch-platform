package com.sn.platform.module.building.service.accountback;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackPageReqVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.accountback.AccountBackDO;
import com.sn.platform.module.building.dal.dataobject.accountlend.AccountLendDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.accountback.AccountBackMapper;
import com.sn.platform.module.building.dal.mysql.accountlend.AccountLendMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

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

    @Override
    public String createAccountBack(AccountBackSaveReqVO createReqVO) {
        // 插入
        AccountBackDO accountBack = BeanUtils.toBean(createReqVO, AccountBackDO.class);
        if (StrUtil.isBlank(accountBack.getCode())) {
            accountBack.setCode("GH" + StrUtil.subSufByLength(IdUtil.getSnowflakeNextIdStr(), 8));
        }
        accountBackMapper.insert(accountBack);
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
        return accountBackMapper.selectById(id);
    }

    @Override
    public PageResult<AccountBackDO> getAccountBackPage(AccountBackPageReqVO pageReqVO) {
        return accountBackMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AccountRespVO> getAccountListByLendCode(String lendCode) {
        AccountLendDO accountLendDO = accountLendMapper.selectOne(
                Wrappers.<AccountLendDO>lambdaQuery()
                        .eq(AccountLendDO::getCode, lendCode)
        );
        if (ObjectUtil.isNull(accountLendDO)) {
            return List.of();
        }
        String accounts = accountLendDO.getAccounts();
        List<String> accountIds = StrUtil.split(accounts, StrUtil.COMMA, true, true);
        if (CollUtil.isEmpty(accountIds)) {
            return List.of();
        }
        List<AccountDO> accountDOList = accountMapper.selectBatchIds(accountIds);
        return BeanUtils.toBean(accountDOList, AccountRespVO.class);
    }

    @Override
    public List<AccountBackDO> getAllAccountBackList(AccountBackPageReqVO pageReqVO) {
        return accountBackMapper.selectAllList(pageReqVO);
    }

}