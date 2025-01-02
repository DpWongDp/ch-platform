package com.sn.platform.module.maintenance.service.repairorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.*;
import com.sn.platform.module.maintenance.dal.dataobject.repairorder.RepairOrderDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 报修工单管理 Service 接口
 *
 * @author 广西文船
 */
public interface RepairOrderService {

    /**
     * 创建保修工单管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRepairOrder(@Valid RepairOrderCreateReqVO createReqVO);

    /**
     * 更新保修工单管理
     *
     * @param updateReqVO 更新信息
     */
    void updateRepairOrder(@Valid RepairOrderUpdateReqVO updateReqVO);

    /**
     * 删除保修工单管理
     *
     * @param id 编号
     */
    void deleteRepairOrder(Long id);

    /**
    * 批量删除保修工单管理
    * @param ids ids
    */
    void deleteBatchRepairOrder(Set<Long> ids);

    /**
     * 获得保修工单管理
     *
     * @param id 编号
     * @return 保修工单管理
     */
    RepairOrderRespVO getRepairOrder(Long id);

    /**
     * 获得保修工单管理列表
     *
     * @param ids 编号
     * @return 保修工单管理列表
     */
    List<RepairOrderDO> getRepairOrderList(Collection<Long> ids);

    /**
     * 获得保修工单管理分页
     *
     * @param pageReqVO 分页查询
     * @return 保修工单管理分页
     */
    PageResult<RepairOrderDO> getRepairOrderPage(RepairOrderPageReqVO pageReqVO);

    /**
     * 获得保修工单管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 保修工单管理列表
     */
    List<RepairOrderDO> getRepairOrderList(RepairOrderExportReqVO exportReqVO);
    /**
     *
     *报修工单统计(根据工单状态)
//     * @param startTime 开启时间，endTime 关闭时间
     * @return 保修工单管理列表
     */
    List countFinishRate(String type);
    /**
     *
     *报修类型统计(树状图)
     * @param type week,month,year
     * @return 保修工单管理列表
     */
    Map countrepairOrderByType(String type);
    /**
     *
     *评分
     * @param repairEvaluationDO 创建评分信息
     */
    void scoreRepairOrderFlowPath(RepairOrderEvaluationReqDO repairEvaluationDO);
    /**
     *
     *派单
     * @param orderId 工单编号
     */
    void  distributionOrderFlowPath(String orderId,Long userId,String procTaskId);
    /**
     *
     *创建工单
     * @param createReqVO 创建工单信息
     */
    Boolean createRepairOrderFlowPath(RepairOrderCreateReqVO createReqVO);
    /**
     *
     *处理工单
     * @param updateReqVO 更新工单信息
     */
    Boolean headerRepairOrderFlowPath( RepairOrderUpdateReqVO updateReqVO);
    /**
     * 审核工单通过管理
     *
     * @param reqVo 创建信息
     * @return 编号
     */
    TaskRespResultDTO approveMaintenance(RepairOrderHandlingReqVo reqVo);

    /**
     *报修工单趋势(统计工单总量)
     * @param type 时间类型
     * @return 编号
     */
    List<CountrepairOrderRespVO>  workOrderTrends(String type);


    /**
     * 统计每年中每个月的维修工单数
     *
     * @return 各月份维修工单数统计
     */
    List<OrderMonthCountRespDTO> countByMonth(BaseCountDTO countDTO);


    /**
     * 统计某月每一天的维修工单数
     *
     * @param countDTO 统计条件
     * @return 本月各天维修工单数统计
     */
    List<OrderDayCountRespDTO> countByDay(BaseCountDTO countDTO);

}
