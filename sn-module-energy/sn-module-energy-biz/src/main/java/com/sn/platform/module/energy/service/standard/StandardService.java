package com.sn.platform.module.energy.service.standard;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardCreateReqVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardExportReqVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardPageReqVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 基准值配置 Service 接口
 *
 * @author 广西文船
 */
public interface StandardService {

    /**
     * 创建基准值配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStandard(@Valid StandardCreateReqVO createReqVO);

    /**
     * 更新基准值配置
     *
     * @param updateReqVO 更新信息
     */
    void updateStandard(@Valid StandardUpdateReqVO updateReqVO);

    /**
     * 删除基准值配置
     *
     * @param id 编号
     */
    void deleteStandard(Long id);

    /**
    * 批量删除基准值配置
    * @param ids ids
    */
    void deleteBatchStandard(Set<Long> ids);

    /**
     * 获得基准值配置
     *
     * @param id 编号
     * @return 基准值配置
     */
    StandardDO getStandard(Long id);

    /**
     * 获得基准值配置列表
     *
     * @param ids 编号
     * @return 基准值配置列表
     */
    List<StandardDO> getStandardList(Collection<Long> ids);

    /**
     * 获得基准值配置分页
     *
     * @param pageReqVO 分页查询
     * @return 基准值配置分页
     */
    PageResult<StandardDO> getStandardPage(StandardPageReqVO pageReqVO);

    /**
     * 获得基准值配置列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 基准值配置列表
     */
    List<StandardDO> getStandardList(StandardExportReqVO exportReqVO);


    /**
    * 获得所有基准值配置列表
    *
    * @return 基准值配置列表
    */
    List<StandardDO> getAllStandardList();

}
