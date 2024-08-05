package com.sn.platform.module.risk.service.assesstask;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.*;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.assesstask.AssessTaskDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 风险评估任务 Service 接口
 *
 * @author 广西文船
 */
public interface AssessTaskService {

    /**
     * 创建风险评估任务
     *
     * @param createReqVO 创建信息
     */
    void createAssessTask(@Valid AssessTaskCreateReqVO createReqVO);

    /**
     * 更新风险评估任务
     *
     * @param updateReqVO 更新信息
     */
    void updateAssessTask(@Valid AssessTaskUpdateReqVO updateReqVO);

    /**
     * 删除风险评估任务
     *
     * @param id 编号
     */
    void deleteAssessTask(Long id);

    /**
    * 批量删除风险评估任务
    * @param ids ids
    */
    void deleteBatchAssessTask(Set<Long> ids);

    /**
     * 获得风险评估任务(查看)
     *
     * @param reqVO 请求参数
     * @return 风险评估任务
     */
    AssessTaskRespVO getAssessTask(ObjectInfoReqVO reqVO);

    /**
     * 获得风险评估(操作)
     *
     * @param reqVO 请求参数
     * @return 风险评估任务
     */
    AssessTaskRespVO handleAssessTask(ObjectInfoReqVO reqVO);

    /**
     * 获得风险评估任务列表
     *
     * @param ids 编号
     * @return 风险评估任务列表
     */
    List<AssessTaskRespVO> getAssessTaskList(Collection<Long> ids);

    /**
     * 获得风险评估任务分页
     *
     * @param pageReqVO 分页查询
     * @return 风险评估任务分页
     */
    PageResult<AssessTaskRespVO> getAssessTaskPage(AssessTaskPageReqVO pageReqVO);

    /**
     * 获得风险评估任务列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险评估任务列表
     */
    List<AssessTaskDO> getAssessTaskList(AssessTaskExportReqVO exportReqVO);

    /**
     * 处理风险评估任务(通过流程)
     * @param reqVO 请求参数
     */
    void approveTask(AssessTaskHandleReqVO reqVO);

    /**
     * 根据报告id获取风险清单列表(分页)
     * @param pageVO 查询条件
     * @return 风险清单列表
     */
    PageResult<RiskReportReqVO> getInfoByExportIdPage(RiskInfoPageReqVO pageVO);


}
