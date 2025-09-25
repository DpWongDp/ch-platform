package com.sn.platform.module.building.service.accountlend;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendPageReqVO;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.accountlend.AccountLendDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产借调 Service 接口
 *
 * @author 超级管理员
 */
public interface AccountLendService extends IService<AccountLendDO> {

    /**
     * 创建资产借调
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAccountLend(@Valid AccountLendSaveReqVO createReqVO);

    /**
     * 更新资产借调
     *
     * @param updateReqVO 更新信息
     */
    void updateAccountLend(@Valid AccountLendSaveReqVO updateReqVO);

    /**
     * 删除资产借调
     *
     * @param id 编号
     */
    void deleteAccountLend(String id);

    /**
     * 获得资产借调
     *
     * @param id 编号
     * @return 资产借调
     */
    AccountLendDO getAccountLend(String id);

    /**
    * 获得所有资产借调列表
    *
    * @param pageReqVO 查询参数
    * @return 所有资产借调列表
    */
    List<AccountLendDO> getAllAccountLendList(AccountLendPageReqVO pageReqVO);

    /**
     * 获得资产借调分页
     *
     * @param pageReqVO 分页查询
     * @return 资产借调分页
     */
    PageResult<AccountLendDO> getAccountLendPage(AccountLendPageReqVO pageReqVO);

    /**
     * 审批资产借调
     */
    void approveAccountLend(@Valid AccountLendSaveReqVO updateReqVO);

    /**
     * 获取资产列表
     * @param accounts 资产id字符串(用逗号分隔)
     * @return 资产列表
     */
    List<AccountDO> getAccountList(String accounts);

    /**
     * 查询资产已借调未归还的列表
     * @param pageReqVO
     * @return
     */
    PageResult<AccountLendDO> selectPageWithoutBack(AccountLendPageReqVO pageReqVO);

}