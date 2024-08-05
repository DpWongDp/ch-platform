package com.sn.platform.module.risk.service.inspectplan;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 安全检查计划 Service 接口
 *
 * @author 广西文船
 */
public interface InspectPlanService extends IService<InspectPlanDO> {

    /**
     * 创建安全检查计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectPlan(@Valid InspectPlanCreateReqVO createReqVO);

    /**
     * 更新安全检查计划
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectPlan(@Valid InspectPlanUpdateReqVO updateReqVO);

    /**
     * 删除安全检查计划
     *
     * @param id 编号
     */
    void deleteInspectPlan(Long id);

    /**
    * 批量删除安全检查计划
    * @param ids ids
    */
    void deleteBatchInspectPlan(Set<Long> ids);

    /**
     * 获得安全检查计划
     *
     * @param id 编号
     * @return 安全检查计划
     */
    InspectPlanDO getInspectPlan(Long id);

    /**
     * 获得安全检查计划列表
     *
     * @param ids 编号
     * @return 安全检查计划列表
     */
    List<InspectPlanDO> getInspectPlanList(Collection<Long> ids);

    /**
     * 获得安全检查计划分页
     *
     * @param pageReqVO 分页查询
     * @return 安全检查计划分页
     */
    PageResult<InspectPlanDO> getInspectPlanPage(InspectPlanPageReqVO pageReqVO);

    /**
     * 获得安全检查计划列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全检查计划列表
     */
    List<InspectPlanDO> getInspectPlanList(InspectPlanExportReqVO exportReqVO);

    /**
     * <h2>启用检查计划</h2>
     * 执行生成检查记录操作
     * @param id 计划ID
     * @return 操作成功 true，操作失败 false
     */
    Boolean enabledInspectPlan(Long id);

    /**
     * <h2>禁用检查计划</h2>
     * 停止生成检查记录操作
     * @param id 计划ID
     * @return 操作成功 true，操作失败 false
     */
    Boolean disableInspectPlan(Long id);
}
