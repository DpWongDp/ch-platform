package com.sn.platform.module.building.service.typeconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigSaveReqVO;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigTreeRespVO;
import com.sn.platform.module.building.dal.dataobject.typeconfig.TypeConfigDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产类型信息管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface TypeConfigService {

    /**
     * 创建资产类型信息管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTypeConfig(@Valid TypeConfigSaveReqVO createReqVO);

    /**
     * 更新资产类型信息管理
     *
     * @param updateReqVO 更新信息
     */
    void updateTypeConfig(@Valid TypeConfigSaveReqVO updateReqVO);

    /**
     * 删除资产类型信息管理
     *
     * @param id 编号
     */
    void deleteTypeConfig(Long id);

    /**
     * 获得资产类型信息管理
     *
     * @param id 编号
     * @return 资产类型信息管理
     */
    TypeConfigDO getTypeConfig(Long id);

    /**
     * 获得资产类型信息管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产类型信息管理分页
     */
    PageResult<TypeConfigDO> getTypeConfigPage(TypeConfigPageReqVO pageReqVO);
    /**
     * 获取空间列表
     * @param id 空间id
     * @return 空间列表
     */
    List<TypeConfigDO> getTypeConfigList(String id);

    /**
     * 返回资产类型树
     * @param id 获取所有就是 id = 0，其余传对应的 id
     * @return 资产类型树
     */
    List<TypeConfigTreeRespVO> getTypeConfigTree(Long id);
}