package com.sn.platform.module.building.service.accountmaintenance;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenancePageReqVO;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenanceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.accountmaintenance.AccountMaintenanceDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产维保 Service 接口
 *
 * @author 超级管理员
 */
public interface AccountMaintenanceService extends IService<AccountMaintenanceDO> {

    /**
     * 创建资产维保
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAccountMaintenance(@Valid AccountMaintenanceSaveReqVO createReqVO);

    /**
     * 更新资产维保
     *
     * @param updateReqVO 更新信息
     */
    void updateAccountMaintenance(@Valid AccountMaintenanceSaveReqVO updateReqVO);

    /**
     * 删除资产维保
     *
     * @param id 编号
     */
    void deleteAccountMaintenance(String id);

    /**
     * 获得资产维保
     *
     * @param id 编号
     * @return 资产维保
     */
    AccountMaintenanceDO getAccountMaintenance(String id);

    /**
    * 获得所有资产维保列表
    *
    * @param pageReqVO 查询参数
    * @return 所有资产维保列表
    */
    List<AccountMaintenanceDO> getAllAccountMaintenanceList(AccountMaintenancePageReqVO pageReqVO);

    /**
     * 获得资产维保分页
     *
     * @param pageReqVO 分页查询
     * @return 资产维保分页
     */
    PageResult<AccountMaintenanceDO> getAccountMaintenancePage(AccountMaintenancePageReqVO pageReqVO);

    /**
     * 派单资产维保
     */
    void dispatchAccountMaintenance(@Valid AccountMaintenanceSaveReqVO updateReqVO);

    /**
     * 处理资产维保
     */
    void disposeAccountMaintenance(@Valid AccountMaintenanceSaveReqVO updateReqVO);

    /**
     * 审批资产维保
     */
    void approveAccountMaintenance(@Valid AccountMaintenanceSaveReqVO updateReqVO);
}