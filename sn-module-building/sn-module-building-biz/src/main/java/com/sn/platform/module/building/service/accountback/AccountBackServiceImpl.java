package com.sn.platform.module.building.service.accountback;

import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.sn.platform.module.building.controller.admin.accountback.vo.*;
import com.sn.platform.module.building.dal.dataobject.accountback.AccountBackDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.util.object.BeanUtils;

import com.sn.platform.module.building.dal.mysql.accountback.AccountBackMapper;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;

/**
 * 资产归还 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class AccountBackServiceImpl extends ServiceImpl<AccountBackMapper, AccountBackDO> implements AccountBackService {

    @Resource
    private AccountBackMapper accountBackMapper;

    @Override
    public String createAccountBack(AccountBackSaveReqVO createReqVO) {
        // 插入
        AccountBackDO accountBack = BeanUtils.toBean(createReqVO, AccountBackDO.class);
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
    public List<AccountBackDO> getAllAccountBackList(AccountBackPageReqVO pageReqVO) {
        return accountBackMapper.selectAllList(pageReqVO);
    }

}