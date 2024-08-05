package com.sn.platform.module.maintenance.service.templateplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplan.TemplatePlanDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 保养计划 Service 接口
 *
 * @author 广西文船
 */
public interface TemplatePlanService {

    /**
     * 创建保养计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTemplatePlan(@Valid TemplatePlanCreateReqVO createReqVO);
    /**
     * 创建保养计划(增加设备版)
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPlan(@Valid TemplatePlanCreateReqVO createReqVO);
    /**
     * 更新保养计划
     *
     * @param updateReqVO 更新信息
     */
    void updateTemplatePlan(@Valid TemplatePlanUpdateReqVO updateReqVO);

    /**
     * 删除保养计划
     *
     * @param id 编号
     */
    void deleteTemplatePlan(Long id);

    /**
    * 批量删除保养计划
    * @param ids ids
    */
    void deleteBatchTemplatePlan(Set<Long> ids);

    /**
     * 获得保养计划
     *
     * @param id 编号
     * @return 保养计划
     */
    TemplatePlanDO getTemplatePlan(Long id);

    /**
     * 获得保养计划列表
     *
     * @param ids 编号
     * @return 保养计划列表
     */
    List<TemplatePlanDO> getTemplatePlanList(Collection<Long> ids);

    /**
     * 获得保养计划分页
     *
     * @param pageReqVO 分页查询
     * @return 保养计划分页
     */
    PageResult<TemplatePlanDO> getTemplatePlanPage(TemplatePlanPageReqVO pageReqVO);

    /**
     * 获得保养计划列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 保养计划列表
     */
    List<TemplatePlanDO> getTemplatePlanList(TemplatePlanExportReqVO exportReqVO);
    /**
     * 更新保养计划
     *
     * @param
     */
    void updateStatusById(Integer status,Long id);

    /**
     * 更新保养计划超时状态
     */
    void updateStatus();
}
