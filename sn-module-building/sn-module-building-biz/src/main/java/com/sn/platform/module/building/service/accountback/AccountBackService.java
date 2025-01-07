package com.sn.platform.module.building.service.accountback;

import java.util.*;
import jakarta.validation.*;
import com.sn.platform.module.building.controller.admin.accountback.vo.*;
import com.sn.platform.module.building.dal.dataobject.accountback.AccountBackDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.extension.service.IService;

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

}