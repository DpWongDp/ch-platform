package com.sn.platform.module.energy.service.efficiencyconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.*;
import com.sn.platform.module.energy.dal.dataobject.efficiencyconfig.EfficiencyConfigDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 能效目标管理 Service 接口
 *
 * @author 超级管理员
 */
public interface EfficiencyConfigService {

    /**
     * 创建能效目标管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEfficiencyConfig(@Valid EfficiencyConfigCreateReqVO createReqVO);

    /**
     * 更新能效目标管理
     *
     * @param updateReqVO 更新信息
     */
    void updateEfficiencyConfig(@Valid EfficiencyConfigUpdateReqVO updateReqVO);

    /**
     * 删除能效目标管理
     *
     * @param id 编号
     */
    void deleteEfficiencyConfig(Long id);

    /**
    * 批量删除能效目标管理
    * @param ids ids
    */
    void deleteBatchEfficiencyConfig(Set<Long> ids);

    /**
     * 获得能效目标管理
     *
     * @param id 编号
     * @return 能效目标管理
     */
    EfficiencyConfigDO getEfficiencyConfig(Long id);

    /**
     * 获得能效目标管理列表
     *
     * @param ids 编号
     * @return 能效目标管理列表
     */
    List<EfficiencyConfigDO> getEfficiencyConfigList(Collection<Long> ids);

    /**
     * 获得能效目标管理分页
     *
     * @param pageReqVO 分页查询
     * @return 能效目标管理分页
     */
    PageResult<EfficiencyConfigRespVO> getEfficiencyConfigPage(EfficiencyConfigPageReqVO pageReqVO);

    /**
     * 获得能效目标管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 能效目标管理列表
     */
    List<EfficiencyConfigDO> getEfficiencyConfigList(EfficiencyConfigExportReqVO exportReqVO);


    /**
    * 获得所有能效目标管理列表
    *
    * @return 能效目标管理列表
    */
    List<EfficiencyConfigDO> getAllEfficiencyConfigList();
    /**
     * 获得所有万元产值能耗/(能效)列表
     *
     * @return 获得所有万元产值能耗/(能效)列表
     */
    PageResult<EfficiencyConfigAnalysisRespVO> getEfficiencyAnalysisPage(@Valid EfficiencyConfigPageReqVO pageVO);
    /**
     * 导出万元产值能耗/(能效)
     *
     * @return 导出万元产值能耗/(能效)列表
     */
   List<EfficiencyConfigAnalysisRespVO> getEfficiencyAnalysisList(@Valid EfficiencyConfigPageReqVO pageVO);
    /**
     * 获得所有设备能耗/(能效)列表分页
     *
     * @return 获得所有设备能耗/(能效)列表分页
     */
    PageResult<EfficiencyDeviceAnalysisRespVO> getEfficiencyDeviceAnalysisPage(@Valid EfficiencyConfigPageReqVO pageVO);
    /**
     * 导出所有设备能耗/(能效)列表
     *
     * @return 导出所有设备能耗/(能效)列表
     */
    List<EfficiencyDeviceAnalysisRespVO> getEfficiencyDeviceAnalysisList(@Valid EfficiencyConfigPageReqVO pageVO);
}
