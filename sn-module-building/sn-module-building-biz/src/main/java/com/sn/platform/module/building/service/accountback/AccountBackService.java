package com.sn.platform.module.building.service.accountback;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackPageReqVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.accountback.AccountBackDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产归还 Service 接口
 *
 * @author 超级管理员
 */
public interface AccountBackService extends IService<AccountBackDO> {

    /**
     * 创建资产归还
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAccountBack(@Valid AccountBackSaveReqVO createReqVO);

    /**
     * 更新资产归还
     *
     * @param updateReqVO 更新信息
     */
    void updateAccountBack(@Valid AccountBackSaveReqVO updateReqVO);

    /**
     * 删除资产归还
     *
     * @param id 编号
     */
    void deleteAccountBack(String id);

    /**
     * 获得资产归还
     *
     * @param id 编号
     * @return 资产归还
     */
    AccountBackDO getAccountBack(String id);

    /**
    * 获得所有资产归还列表
    *
    * @param pageReqVO 查询参数
    * @return 所有资产归还列表
    */
    List<AccountBackDO> getAllAccountBackList(AccountBackPageReqVO pageReqVO);

    /**
     * 获得资产归还分页
     *
     * @param pageReqVO 分页查询
     * @return 资产归还分页
     */
    PageResult<AccountBackDO> getAccountBackPage(AccountBackPageReqVO pageReqVO);

    /**
     * 通过借调记录编码查询资产列表
     */
    List<AccountRespVO> getAccountListByLendCode(String lendCode);

}