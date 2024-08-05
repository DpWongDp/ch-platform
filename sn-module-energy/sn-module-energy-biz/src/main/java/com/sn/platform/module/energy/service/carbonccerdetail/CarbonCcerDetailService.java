package com.sn.platform.module.energy.service.carbonccerdetail;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonccerdetail.CarbonCcerDetailDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳中和CCER明细 Service 接口
 *
 * @author 超级管理员
 */
public interface CarbonCcerDetailService {

    /**
     * 创建碳中和CCER明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonCcerDetail(@Valid CarbonCcerDetailCreateReqVO createReqVO);

    /**
     * 更新碳中和CCER明细
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonCcerDetail(@Valid CarbonCcerDetailUpdateReqVO updateReqVO);

    /**
     * 删除碳中和CCER明细
     *
     * @param id 编号
     */
    void deleteCarbonCcerDetail(Long id);

    /**
    * 批量删除碳中和CCER明细
    * @param ids ids
    */
    void deleteBatchCarbonCcerDetail(Set<Long> ids);

    /**
     * 获得碳中和CCER明细
     *
     * @param id 编号
     * @return 碳中和CCER明细
     */
    CarbonCcerDetailDO getCarbonCcerDetail(Long id);

    /**
     * 获得碳中和CCER明细列表
     *
     * @param ids 编号
     * @return 碳中和CCER明细列表
     */
    List<CarbonCcerDetailDO> getCarbonCcerDetailList(Collection<Long> ids);

    /**
     * 获得碳中和CCER明细分页
     *
     * @param pageReqVO 分页查询
     * @return 碳中和CCER明细分页
     */
    PageResult<CarbonCcerDetailDO> getCarbonCcerDetailPage(CarbonCcerDetailPageReqVO pageReqVO);

    /**
     * 获得碳中和CCER明细列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳中和CCER明细列表
     */
    List<CarbonCcerDetailDO> getCarbonCcerDetailList(CarbonCcerDetailExportReqVO exportReqVO);


    /**
    * 获得所有碳中和CCER明细列表
    *
    * @return 碳中和CCER明细列表
    */
    List<CarbonCcerDetailDO> getAllCarbonCcerDetailList();

}
