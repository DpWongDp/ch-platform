package com.sn.platform.module.energy.service.carbonneutralizeccer;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeccer.CarbonNeutralizeCcerDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳中和CCER Service 接口
 *
 * @author 超级管理员
 */
public interface CarbonNeutralizeCcerService {

    /**
     * 创建碳中和CCER
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonNeutralizeCcer(@Valid CarbonNeutralizeCcerCreateReqVO createReqVO);

    /**
     * 更新碳中和CCER
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonNeutralizeCcer(@Valid CarbonNeutralizeCcerUpdateReqVO updateReqVO);

    /**
     * 删除碳中和CCER
     *
     * @param id 编号
     */
    void deleteCarbonNeutralizeCcer(Long id);

    /**
    * 批量删除碳中和CCER
    * @param ids ids
    */
    void deleteBatchCarbonNeutralizeCcer(Set<Long> ids);

    /**
     * 获得碳中和CCER
     *
     * @param id 编号
     * @return 碳中和CCER
     */
    CarbonNeutralizeCcerDO getCarbonNeutralizeCcer(Long id);

    /**
     * 获得碳中和CCER列表
     *
     * @param ids 编号
     * @return 碳中和CCER列表
     */
    List<CarbonNeutralizeCcerDO> getCarbonNeutralizeCcerList(Collection<Long> ids);

    /**
     * 获得碳中和CCER分页
     *
     * @param pageReqVO 分页查询
     * @return 碳中和CCER分页
     */
    PageResult<CarbonNeutralizeCcerDO> getCarbonNeutralizeCcerPage(CarbonNeutralizeCcerPageReqVO pageReqVO);

    /**
     * 获得碳中和CCER列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳中和CCER列表
     */
    List<CarbonNeutralizeCcerDO> getCarbonNeutralizeCcerList(CarbonNeutralizeCcerExportReqVO exportReqVO);


    /**
    * 获得所有碳中和CCER列表
    *
    * @return 碳中和CCER列表
    */
    List<CarbonNeutralizeCcerDO> getAllCarbonNeutralizeCcerList();

}
