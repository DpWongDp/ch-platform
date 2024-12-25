package com.sn.platform.module.building.service.storebill;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.storebill.vo.StoreBillPageReqVO;
import com.sn.platform.module.building.controller.admin.storebill.vo.StoreBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.storebill.StoreBillDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产入库出库管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface StoreBillService {

    /**
     * 创建资产入库出库管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStoreBill(@Valid StoreBillSaveReqVO createReqVO);

    /**
     * 更新资产入库出库管理
     *
     * @param updateReqVO 更新信息
     */
    void updateStoreBill(@Valid StoreBillSaveReqVO updateReqVO);

    /**
     * 删除资产入库出库管理
     *
     * @param id 编号
     */
    void deleteStoreBill(Long id);

    /**
     * 获得资产入库出库管理
     *
     * @param id 编号
     * @return 资产入库出库管理
     */
    StoreBillDO getStoreBill(Long id);

    /**
     * 获得资产入库出库管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产入库出库管理分页
     */
    PageResult<StoreBillDO> getStoreBillPage(StoreBillPageReqVO pageReqVO);
    /**
     * 获得资产入库出库管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产入库出库管理分页
     */
    List<StoreBillDO> getStoreBillList(StoreBillPageReqVO pageReqVO);
}