package com.sn.platform.module.energy.service.carbonpricedata;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonpricedata.CarbonPriceDataDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳定价数据 Service 接口
 *
 * @author 超级管理员
 */
public interface CarbonPriceDataService {

    /**
     * 创建碳定价数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonPriceData(@Valid CarbonPriceDataCreateReqVO createReqVO);

    /**
     * 更新碳定价数据
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonPriceData(@Valid CarbonPriceDataUpdateReqVO updateReqVO);

    /**
     * 删除碳定价数据
     *
     * @param id 编号
     */
    void deleteCarbonPriceData(Long id);

    /**
    * 批量删除碳定价数据
    * @param ids ids
    */
    void deleteBatchCarbonPriceData(Set<Long> ids);

    /**
     * 获得碳定价数据
     *
     * @param id 编号
     * @return 碳定价数据
     */
    CarbonPriceDataDO getCarbonPriceData(Long id);

    /**
     * 获得碳定价数据列表
     *
     * @param ids 编号
     * @return 碳定价数据列表
     */
    List<CarbonPriceDataDO> getCarbonPriceDataList(Collection<Long> ids);

    /**
     * 获得碳定价数据分页
     *
     * @param pageReqVO 分页查询
     * @return 碳定价数据分页
     */
    PageResult<CarbonPriceDataDO> getCarbonPriceDataPage(CarbonPriceDataPageReqVO pageReqVO);

    /**
     * 获得碳定价数据列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳定价数据列表
     */
    List<CarbonPriceDataDO> getCarbonPriceDataList(CarbonPriceDataExportReqVO exportReqVO);


    /**
    * 获得所有碳定价数据列表
    *
    * @return 碳定价数据列表
    */
    List<CarbonPriceDataDO> getAllCarbonPriceDataList();

}
