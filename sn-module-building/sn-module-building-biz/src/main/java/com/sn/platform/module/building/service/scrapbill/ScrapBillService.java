package com.sn.platform.module.building.service.scrapbill;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.scrapbill.vo.ScrapBillPageReqVO;
import com.sn.platform.module.building.controller.admin.scrapbill.vo.ScrapBillSaveReqVO;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillHandleReqVO;
import com.sn.platform.module.building.dal.dataobject.scrapbill.ScrapBillDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产报废报丢转移管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface ScrapBillService {

    /**
     * 创建资产报废报丢转移管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createScrapBill(@Valid ScrapBillSaveReqVO createReqVO);
    /**
     * 创建资产报废报丢转移管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCurrencyScrapBill(ScrapBillSaveReqVO createReqVO);
    /**
     * 更新资产报废报丢转移管理
     *
     * @param updateReqVO 更新信息
     */
    void updateScrapBill(@Valid ScrapBillSaveReqVO updateReqVO);

    /**
     * 删除资产报废报丢转移管理
     *
     * @param id 编号
     */
    void deleteScrapBill(Long id);

    /**
     * 获得资产报废报丢转移管理
     *
     * @param id 编号
     * @return 资产报废报丢转移管理
     */
    ScrapBillDO getScrapBill(Long id);

    /**
     * 获得资产报废报丢转移管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产报废报丢转移管理分页
     */
    PageResult<ScrapBillDO> getScrapBillPage(ScrapBillPageReqVO pageReqVO);
    /**
     * 获得资产报废报丢转移管理列表
     *
     * @param pageReqVO 分页查询
     * @return 资产报废报丢转移管理列表
     */
    List<ScrapBillDO> getScrapBillList(ScrapBillPageReqVO pageReqVO);

    /**
     * 处理报废报丢审核
     * @param pageReqVO
     * @return
     */
    Boolean handleProcessOrder(@Valid UseBillHandleReqVO pageReqVO);
}