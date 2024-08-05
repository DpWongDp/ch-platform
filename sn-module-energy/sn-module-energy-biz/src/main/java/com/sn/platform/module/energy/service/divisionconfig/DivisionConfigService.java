package com.sn.platform.module.energy.service.divisionconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.*;
import com.sn.platform.module.energy.dal.dataobject.divisionconfig.DivisionConfigDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 产值录入管理 Service 接口
 *
 * @author 超级管理员
 */
public interface DivisionConfigService {

    /**
     * 创建产值录入管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDivisionConfig(@Valid DivisionConfigCreateReqVO createReqVO);

    /**
     * 更新产值录入管理
     *
     * @param updateReqVO 更新信息
     */
    void updateDivisionConfig(@Valid DivisionConfigUpdateReqVO updateReqVO);

    /**
     * 删除产值录入管理
     *
     * @param id 编号
     */
    void deleteDivisionConfig(Long id);

    /**
    * 批量删除产值录入管理
    * @param ids ids
    */
    void deleteBatchDivisionConfig(Set<Long> ids);

    /**
     * 获得产值录入管理
     *
     * @param id 编号
     * @return 产值录入管理
     */
    DivisionConfigDO getDivisionConfig(Long id);

    /**
     * 获得产值录入管理列表
     *
     * @param ids 编号
     * @return 产值录入管理列表
     */
    List<DivisionConfigDO> getDivisionConfigList(Collection<Long> ids);

    /**
     * 获得产值录入管理分页
     *
     * @param pageReqVO 分页查询
     * @return 产值录入管理分页
     */
    PageResult<DivisionConfigRespVO> getDivisionConfigPage(DivisionConfigPageReqVO pageReqVO);

    /**
     * 获得产值录入管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 产值录入管理列表
     */
    List<DivisionConfigDO> getDivisionConfigList(DivisionConfigExportReqVO exportReqVO);


    /**
    * 获得所有产值录入管理列表
    *
    * @return 产值录入管理列表
    */
    List<DivisionConfigDO> getAllDivisionConfigList();

}
