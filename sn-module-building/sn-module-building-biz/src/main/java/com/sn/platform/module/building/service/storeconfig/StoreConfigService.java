package com.sn.platform.module.building.service.storeconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 仓库信息管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface StoreConfigService {

    /**
     * 创建仓库信息管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStoreConfig(@Valid StoreConfigSaveReqVO createReqVO);

    /**
     * 更新仓库信息管理
     *
     * @param updateReqVO 更新信息
     */
    void updateStoreConfig(@Valid StoreConfigSaveReqVO updateReqVO);

    /**
     * 删除仓库信息管理
     *
     * @param id 编号
     */
    void deleteStoreConfig(Long id);

    /**
     * 获得仓库信息管理
     *
     * @param id 编号
     * @return 仓库信息管理
     */
    StoreConfigDO getStoreConfig(Long id);

    /**
     * 获得仓库信息管理分页
     *
     * @param pageReqVO 分页查询
     * @return 仓库信息管理分页
     */
    PageResult<StoreConfigDO> getStoreConfigPage(StoreConfigPageReqVO pageReqVO);
    /**
     * 获取空间列表
     * @param id 空间id
     * @return 空间列表
     */
    List<StoreConfigDO> getStoreList(String id);

}