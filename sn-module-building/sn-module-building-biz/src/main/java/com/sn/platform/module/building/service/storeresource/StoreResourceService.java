package com.sn.platform.module.building.service.storeresource;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.storeresource.vo.StoreResourcePageReqVO;
import com.sn.platform.module.building.controller.admin.storeresource.vo.StoreResourceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import jakarta.validation.Valid;

/**
 * 资产仓库台账信息中间 Service 接口
 *
 * @author 顺德农商行
 */
public interface StoreResourceService {

    /**
     * 创建资产仓库台账信息中间
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStoreResource(@Valid StoreResourceSaveReqVO createReqVO);

    /**
     * 更新资产仓库台账信息中间
     *
     * @param updateReqVO 更新信息
     */
    void updateStoreResource(@Valid StoreResourceSaveReqVO updateReqVO);

    /**
     * 删除资产仓库台账信息中间
     *
     * @param id 编号
     */
    void deleteStoreResource(Long id);

    /**
     * 获得资产仓库台账信息中间
     *
     * @param id 编号
     * @return 资产仓库台账信息中间
     */
    StoreResourceDO getStoreResource(Long id);

    /**
     * 获得资产仓库台账信息中间分页
     *
     * @param pageReqVO 分页查询
     * @return 资产仓库台账信息中间分页
     */
    PageResult<StoreResourceDO> getStoreResourcePage(StoreResourcePageReqVO pageReqVO);

}