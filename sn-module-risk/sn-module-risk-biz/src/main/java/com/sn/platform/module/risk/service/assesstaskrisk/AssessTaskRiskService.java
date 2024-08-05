package com.sn.platform.module.risk.service.assesstaskrisk;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.RiskRangeVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.*;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.dal.dataobject.assesstaskrisk.AssessTaskRiskDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 风险评估任务-风险清单 Service 接口
 *
 * @author 广西文船
 */
public interface AssessTaskRiskService {

    /**
     * 根据风险范围获取风险清单
     * @param rangeVO 范围信息
     * @return 清单列表
     */
    List<RiskInfoRespVO> getTaskRiskByRange(@Valid RiskRangeVO rangeVO);

    /**
     * 根据风险范围，找到今年的所有风险清单进行批量插入
     * @param rangeVO 范围信息
     * @param assessTaskId 风险评估任务id
     */
    void batchCreateByRange(RiskRangeVO rangeVO, Long assessTaskId);

    /**
     * 创建风险评估任务-风险清单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAssessTaskRisk(@Valid AssessTaskRiskCreateReqVO createReqVO);

    /**
     * 更新风险评估任务-风险清单
     *
     * @param updateReqVO 更新信息
     */
    void updateAssessTaskRisk(@Valid AssessTaskRiskUpdateReqVO updateReqVO);

    /**
     * 批量更新排序或备注信息
     * @param vos
     */
    void batchUpdate(@Valid List<UpdateSortReqVO> vos);

    /**
     * 删除风险评估任务-风险清单
     *
     * @param id 编号
     */
    void deleteAssessTaskRisk(Long id);

    /**
     * 删除风险清单并解除风险评估任务信息
     * @param id 编号
     * @param version 版本
     */
    void deleteRiskInfo(Long id,Integer version);

    /**
    * 批量删除风险评估任务-风险清单
    * @param ids ids
    */
    void deleteBatchAssessTaskRisk(Set<Long> ids);

    /**
     * 获得风险评估任务-风险清单
     *
     * @param id 编号
     * @return 风险评估任务-风险清单
     */
    AssessTaskRiskDO getAssessTaskRisk(Long id);

    /**
     * 获得风险评估任务-风险清单列表
     *
     * @param ids 编号
     * @return 风险评估任务-风险清单列表
     */
    List<AssessTaskRiskDO> getAssessTaskRiskList(Collection<Long> ids);

    /**
     * 获得风险评估任务-风险清单分页
     *
     * @param pageReqVO 分页查询
     * @return 风险评估任务-风险清单分页
     */
    PageResult<AssessTaskRiskRespVO> getAssessTaskRiskPage(AssessTaskRiskPageReqVO pageReqVO);

    /**
     * 获得风险评估任务-风险清单列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险评估任务-风险清单列表
     */
    List<AssessTaskRiskDO> getAssessTaskRiskList(AssessTaskRiskExportReqVO exportReqVO);

    /**
     * 处理风险评估任务(处理流程)
     * @param reqVO 请求参数
     */
    void approveTask(AssessTaskRiskHandleReqVO reqVO);

    /**
     * 校验是否所有任务都已审核
     * @param assessTaskId 风险评估id
     * @return 校验结果
     */
    Boolean validateAllAudit(Long assessTaskId);

}
