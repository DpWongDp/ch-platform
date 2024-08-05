package com.sn.platform.module.risk.service.inspectplantask;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplantask.InspectPlanTaskDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 检查计划任务 Service 接口
 *
 * @author 广西文船
 */
public interface InspectPlanTaskService {

    /**
     * 创建检查计划任务
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectPlanTask(@Valid InspectPlanTaskCreateReqVO createReqVO);

    /**
     * 更新检查计划任务
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectPlanTask(@Valid InspectPlanTaskUpdateReqVO updateReqVO);

    /**
     * 删除检查计划任务
     *
     * @param id 编号
     */
    void deleteInspectPlanTask(Long id);

    /**
    * 批量删除检查计划任务
    * @param ids ids
    */
    void deleteBatchInspectPlanTask(Set<Long> ids);

    /**
     * 获得检查计划任务
     *
     * @param id 编号
     * @return 检查计划任务
     */
    InspectPlanTaskDO getInspectPlanTask(Long id);

    /**
     * 获得检查计划任务列表
     *
     * @param ids 编号
     * @return 检查计划任务列表
     */
    List<InspectPlanTaskDO> getInspectPlanTaskList(Collection<Long> ids);

    /**
     * 获得检查计划任务分页
     *
     * @param pageReqVO 分页查询
     * @return 检查计划任务分页
     */
    PageResult<InspectPlanTaskDO> getInspectPlanTaskPage(InspectPlanTaskPageReqVO pageReqVO);

    /**
     * 获得检查计划任务列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 检查计划任务列表
     */
    List<InspectPlanTaskDO> getInspectPlanTaskList(InspectPlanTaskExportReqVO exportReqVO);
    
    /**
     * baseMapper
     */
    BaseMapperX<InspectPlanTaskDO> getBaseMapper();
}
