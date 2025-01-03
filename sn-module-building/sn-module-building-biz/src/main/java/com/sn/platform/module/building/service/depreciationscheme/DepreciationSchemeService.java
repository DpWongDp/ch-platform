package com.sn.platform.module.building.service.depreciationscheme;

import java.util.*;
import jakarta.validation.*;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.*;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 资产折旧方案 Service 接口
 *
 * @author 超级管理员
 */
public interface DepreciationSchemeService extends IService<DepreciationSchemeDO> {

    /**
     * 创建资产折旧方案
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createDepreciationScheme(@Valid DepreciationSchemeSaveReqVO createReqVO);

    /**
     * 更新资产折旧方案
     *
     * @param updateReqVO 更新信息
     */
    void updateDepreciationScheme(@Valid DepreciationSchemeSaveReqVO updateReqVO);

    /**
     * 删除资产折旧方案
     *
     * @param id 编号
     */
    void deleteDepreciationScheme(String id);

    /**
     * 获得资产折旧方案
     *
     * @param id 编号
     * @return 资产折旧方案
     */
    DepreciationSchemeDO getDepreciationScheme(String id);

    /**
    * 获得所有资产折旧方案列表
    *
    * @param pageReqVO 查询参数
    * @return 所有资产折旧方案列表
    */
    List<DepreciationSchemeDO> getAllDepreciationSchemeList(DepreciationSchemePageReqVO pageReqVO);

    /**
     * 获得资产折旧方案分页
     *
     * @param pageReqVO 分页查询
     * @return 资产折旧方案分页
     */
    PageResult<DepreciationSchemeDO> getDepreciationSchemePage(DepreciationSchemePageReqVO pageReqVO);

}