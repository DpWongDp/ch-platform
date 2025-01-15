package com.sn.platform.module.building.service.accountlend;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendPageReqVO;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.accountlend.AccountLendDO;
import com.sn.platform.module.building.dal.mysql.accountlend.AccountLendMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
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

    @Override
    public String createAccountLend(AccountLendSaveReqVO createReqVO) {
        // 插入
        AccountLendDO accountLend = BeanUtils.toBean(createReqVO, AccountLendDO.class);
        if (StrUtil.isBlank(accountLend.getCode())) {
            accountLend.setCode("JD" + StrUtil.subSufByLength(IdUtil.getSnowflakeNextIdStr(), 8));
        }
        accountLend.setStatus(0);
        accountLendMapper.insert(accountLend);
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
    public void approveAccountLend(AccountLendSaveReqVO updateReqVO) {
        AccountLendDO accountLendDO = validateAccountLendExists(updateReqVO.getId());
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        if (!NumberUtil.equals(loginUserId, accountLendDO.getAuditor())) {
            throw exception("您不是审批人");
        }
        // 更新
        AccountLendDO updateObj = BeanUtils.toBean(updateReqVO, AccountLendDO.class);
        accountLendMapper.updateById(updateObj);
    }

    @Override
    public List<AccountLendDO> getAllAccountLendList(AccountLendPageReqVO pageReqVO) {
        return accountLendMapper.selectAllList(pageReqVO);
    }

}