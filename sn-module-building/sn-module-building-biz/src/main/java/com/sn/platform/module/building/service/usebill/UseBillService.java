package com.sn.platform.module.building.service.usebill;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillApproveReqVO;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillPageReqVO;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.usebill.UseBillDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产领用退库管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface UseBillService {

    /**
     * 创建资产领用退库管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createUseBill(@Valid UseBillSaveReqVO createReqVO);

    /**
     * 更新资产领用退库管理
     *
     * @param updateReqVO 更新信息
     */
    void updateUseBill(@Valid UseBillSaveReqVO updateReqVO);

    /**
     * 删除资产领用退库管理
     *
     * @param id 编号
     */
    void deleteUseBill(Long id);

    /**
     * 获得资产领用退库管理
     *
     * @param id 编号
     * @return 资产领用退库管理
     */
    UseBillDO getUseBill(Long id);

    /**
     * 获得资产领用退库管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产领用退库管理分页
     */
    PageResult<UseBillDO> getUseBillPage(UseBillPageReqVO pageReqVO);
    /**
     * 获得资产领用退库管理列表
     *
     * @param pageReqVO 分页查询
     * @return 资产领用退库管理列表
     */
    List<UseBillDO> getUseBillList(UseBillPageReqVO pageReqVO);
    /**
     * 审核工单数据
     * @param useBillSaveReqVO 审批信息
     * @return 资产领用退库管理
     */
    Boolean handleProcessOrder(@Valid UseBillApproveReqVO useBillSaveReqVO);

    /**
     * 根据领用工单编号获取有效资产list(过滤掉维修中、已报修、已报丢及在流程中的资产)
     * @param orderCode 领用工单code
     * @return 有效资产list
     */
    List<AccountDO> getAccountList(String orderCode);
}