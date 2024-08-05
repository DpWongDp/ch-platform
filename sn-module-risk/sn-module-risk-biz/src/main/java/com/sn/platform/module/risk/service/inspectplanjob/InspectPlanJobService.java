package com.sn.platform.module.risk.service.inspectplanjob;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanjob.InspectPlanJobDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 检查计划定时任务 Service 接口
 *
 * @author 广西文船
 */
public interface InspectPlanJobService {

    /**
     * 创建检查计划定时任务
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectPlanJob(@Valid InspectPlanJobCreateReqVO createReqVO);

    /**
     * 更新检查计划定时任务
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectPlanJob(@Valid InspectPlanJobUpdateReqVO updateReqVO);

    /**
     * 删除检查计划定时任务
     *
     * @param id 编号
     */
    void deleteInspectPlanJob(Long id);

    /**
    * 批量删除检查计划定时任务
    * @param ids ids
    */
    void deleteBatchInspectPlanJob(Set<Long> ids);

    /**
     * 获得检查计划定时任务
     *
     * @param id 编号
     * @return 检查计划定时任务
     */
    InspectPlanJobDO getInspectPlanJob(Long id);

    /**
     * 获得检查计划定时任务列表
     *
     * @param ids 编号
     * @return 检查计划定时任务列表
     */
    List<InspectPlanJobDO> getInspectPlanJobList(Collection<Long> ids);

    /**
     * 获得检查计划定时任务分页
     *
     * @param pageReqVO 分页查询
     * @return 检查计划定时任务分页
     */
    PageResult<InspectPlanJobDO> getInspectPlanJobPage(InspectPlanJobPageReqVO pageReqVO);

    /**
     * 获得检查计划定时任务列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 检查计划定时任务列表
     */
    List<InspectPlanJobDO> getInspectPlanJobList(InspectPlanJobExportReqVO exportReqVO);
    
    /**
     * baseMapper
     */
    BaseMapperX<InspectPlanJobDO> getBaseMapper();
}
