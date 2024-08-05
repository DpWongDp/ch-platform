package com.sn.platform.module.assets.service.productplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.productplan.vo.*;
import com.sn.platform.module.assets.dal.dataobject.productplan.ProductPlanDO;
import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 生产计划 Service 接口
 *
 * @author ZhangHH
 */
public interface ProductPlanService {

    /**
     * 创建生产计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductPlan(@Valid ProductPlanCreateReqVO createReqVO);

    /**
     * 更新生产计划
     *
     * @param updateReqVO 更新信息
     */
    void updateProductPlan(@Valid ProductPlanUpdateReqVO updateReqVO);

    /**
     * 删除生产计划
     *
     * @param id 编号
     */
    void deleteProductPlan(Long id);

    /**
    * 批量删除生产计划
    * @param ids ids
    */
    void deleteBatchProductPlan(Set<Long> ids);

    /**
     * 获得生产计划
     *
     * @param id 编号
     * @return 生产计划
     */
    ProductPlanDO getProductPlan(Long id);

    /**
     * 获得生产计划列表
     *
     * @param ids 编号
     * @return 生产计划列表
     */
    List<ProductPlanDO> getProductPlanList(Collection<Long> ids);

    /**
     * 获得生产计划分页
     *
     * @param pageReqVO 分页查询
     * @return 生产计划分页
     */
    PageResult<ProductPlanDO> getProductPlanPage(ProductPlanPageReqVO pageReqVO);

    /**
     * 获得生产计划列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 生产计划列表
     */
    List<ProductPlanDO> getProductPlanList(ProductPlanExportReqVO exportReqVO);


    /**
    * 获得所有生产计划列表
    *
    * @return 生产计划列表
    */
    List<ProductPlanDO> getAllProductPlanList(ProductPlanExportReqVO productPlanExportReqVO);
    /**
    * 同步生产计划工艺
    * @param o
    * @author ZHH
    */
    void updateProductPlanJob(Object o);

    List<ProcessTypeRespVO> getProcessTypeList();

    ProductPlanCountRespVO productionDispatch(Integer processType, boolean isMacro);

    List<ProductPlanCountRespVO> productionDispatchSix(Integer processType, boolean isMacro);

    BigDecimal completedThisYear(Integer processType);

    BigDecimal completedThisMonth(Integer processType);

    BigDecimal completedThisWeek(Integer processType);

    ProductPlanCountRespVO getThisWeekProcessProgress(Integer processType);

    List<ProductPlanCountTempRespVO> getWeekVolumeRate(Integer processType);

}
