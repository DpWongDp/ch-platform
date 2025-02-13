package com.sn.platform.module.building.service.purchase;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.purchase.vo.PurchasePageReqVO;
import com.sn.platform.module.building.controller.admin.purchase.vo.PurchaseRespVO;
import com.sn.platform.module.building.controller.admin.purchase.vo.PurchaseSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.purchase.PurchaseDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 采购 Service 接口
 *
 * @author 超级管理员
 */
public interface PurchaseService extends IService<PurchaseDO> {

    /**
     * 创建采购
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPurchase(@Valid PurchaseSaveReqVO createReqVO);

    /**
     * 更新采购
     *
     * @param updateReqVO 更新信息
     */
    void updatePurchase(@Valid PurchaseSaveReqVO updateReqVO);

    /**
     * 删除采购
     *
     * @param id 编号
     */
    void deletePurchase(Long id);

    /**
     * 获得采购
     *
     * @param id 编号
     * @return 采购
     */
    PurchaseRespVO getPurchase(Long id);

    /**
    * 获得所有采购列表
    *
    * @param pageReqVO 查询参数
    * @return 所有采购列表
    */
    List<PurchaseRespVO> getAllPurchaseList(PurchasePageReqVO pageReqVO);

    /**
     * 获得采购分页
     *
     * @param pageReqVO 分页查询
     * @return 采购分页
     */
    PageResult<PurchaseDO> getPurchasePage(PurchasePageReqVO pageReqVO);

    /**
     * 采购单审批
     * @param reqVO 采购单信息
     */
    void approve(PurchaseSaveReqVO reqVO);

    /**
     * 根据采购单信息查询资产列表信息
     * @param purchaseDO 采购单信息
     * @return 资产列表
     */
    List<AccountDO> getAccountListByPurchase(PurchaseDO purchaseDO);

}