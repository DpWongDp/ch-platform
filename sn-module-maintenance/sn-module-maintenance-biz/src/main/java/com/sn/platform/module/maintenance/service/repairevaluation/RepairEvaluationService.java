package com.sn.platform.module.maintenance.service.repairevaluation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.repairevaluation.RepairEvaluationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 报修工单评价管理 Service 接口
 *
 * @author 广西文船
 */
public interface RepairEvaluationService {

    /**
     * 创建报修工单评价管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRepairEvaluation(@Valid RepairEvaluationCreateReqVO createReqVO);

    /**
     * 更新报修工单评价管理
     *
     * @param updateReqVO 更新信息
     */
    void updateRepairEvaluation(@Valid RepairEvaluationUpdateReqVO updateReqVO);

    /**
     * 删除报修工单评价管理
     *
     * @param id 编号
     */
    void deleteRepairEvaluation(Long id);

    /**
    * 批量删除报修工单评价管理
    * @param ids ids
    */
    void deleteBatchRepairEvaluation(Set<Long> ids);

    /**
     * 获得报修工单评价管理
     *
     * @param id 编号
     * @return 报修工单评价管理
     */
    RepairEvaluationDO getRepairEvaluation(Long id);

    /**
     * 获得报修工单评价管理列表
     *
     * @param ids 编号
     * @return 报修工单评价管理列表
     */
    List<RepairEvaluationDO> getRepairEvaluationList(Collection<Long> ids);

    /**
     * 获得报修工单评价管理分页
     *
     * @param pageReqVO 分页查询
     * @return 报修工单评价管理分页
     */
    PageResult<RepairEvaluationDO> getRepairEvaluationPage(RepairEvaluationPageReqVO pageReqVO);

    /**
     * 获得报修工单评价管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 报修工单评价管理列表
     */
    List<RepairEvaluationDO> getRepairEvaluationList(RepairEvaluationExportReqVO exportReqVO);


    /**
    * 获得所有报修工单评价管理列表
    *
    * @return 报修工单评价管理列表
    */
    List<RepairEvaluationDO> getAllRepairEvaluationList();

    /**
     * 根据传入时间类型返回数据
     */
    Map countEvaluation(String type);
}
