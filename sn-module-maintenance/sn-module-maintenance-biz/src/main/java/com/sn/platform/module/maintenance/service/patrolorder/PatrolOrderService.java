package com.sn.platform.module.maintenance.service.patrolorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.*;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.MaintenanceDeviceRespVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdeitems.PatrolOrderDeitemsDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorder.TemplateOrderDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 巡检工单记录管理 Service 接口
 *
 * @author 广西文船
 */
public interface PatrolOrderService {

    /**
     * 创建巡检工单记录管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolOrder(@Valid PatrolOrderCreateReqVO createReqVO);


    PatrolOrderDO createPatrolOrder(@Valid PatrolOrderCreateReqVO createReqVO, Integer dispatchStatus, Long planUserId);

    /**
     * 更新巡检工单记录管理
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolOrder(@Valid PatrolOrderUpdateReqVO updateReqVO);

    /**
     * 删除巡检工单记录管理
     *
     * @param id 编号
     */
    void deletePatrolOrder(Long id);

    /**
    * 批量删除巡检工单记录管理
    * @param ids ids
    */
    void deleteBatchPatrolOrder(Set<Long> ids);

    /**
     * 获得巡检工单记录管理
     *
     * @param id 编号
     * @return 巡检工单记录管理
     */
    PatrolOrderRespVO getPatrolOrder(Long id);

    /**
     * 获得巡检工单记录管理列表
     *
     * @param ids 编号
     * @return 巡检工单记录管理列表
     */
    List<PatrolOrderDO> getPatrolOrderList(Collection<Long> ids);

    /**
     * 获得巡检工单记录管理分页
     *
     * @param pageReqVO 分页查询
     * @return 巡检工单记录管理分页
     */
    PageResult<PatrolOrderRespVO> getPatrolOrderPage(PatrolOrderPageReqVO pageReqVO);

    /**
     * 获得巡检工单记录管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 巡检工单记录管理列表
     */
    List<PatrolOrderDO> getPatrolOrderList(PatrolOrderExportReqVO exportReqVO);


    /**
    * 获得所有巡检工单记录管理列表
    *
    * @return 巡检工单记录管理列表
    */
    List<PatrolOrderDO> getAllPatrolOrderList();

    /**
     * 审核工单通过管理
     *
     * @param templateOrderHandlingReqVo 创建信息
     * @return 编号
     */
    Boolean approveMaintenance(PatrolMaintenanceReqVO reqVO);
    /**
     * 审核工单通过管理
     *
     * @param templateOrderHandlingReqVo 创建信息
     * @return 编号
     */
    Boolean rejectMaintenance(PatrolMaintenanceReqVO reqVO);
    /**
     * 处理工单通过管理
     *
     * @param handleReqVO 创建信息
     * @return 编号
     */
    void handlerMaintenance(PatrolOrderHandleReqVO handleReqVO);
    /**
     * 创建工单通过管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    void createMaintenance(PatrolOrderCreateReqVO createReqVO);
    /**
     * 转派工单管理
     *
     * @param id 工单id
     * @return 编号
     */
    void distributionMaintenance(Long id,Long userId,String procTaskId);
    /**
     * 维保设备统计(树状图)
     *
     * @param type 查询条件 统计维度(week,month,year)
     * @return 工单记录管理列表
     */
    List<MaintenanceDeviceRespVO>  countDevice(String type);
    /**
     * 维保工单统计(根据工单状态)
     *
     * @param 时间类型
     * @return 工单记录管理列表
     */
    List<PatrolAnalysisOrderRespVO> countFinishRate(String type);
    /**
     * 设备的处理情况(饼状图)
     *
     * @param type 查询条件
     * @return 工单记录管理列表
     */
    List<PatrolAnalysisOrderRespVO> countDeviceStatus(String type);
    /**
     * 根据设备id获取题目
     *
     * @param
     * @return 设备关联的题目列表
     */
    List<PatrolOrderDeitemsDO> getDevideItems(Long id);

    /**
     * 定时任务
     * */
    public void createPatrolOrderByJob();

    /**
     * 通过设备id获取工单
     * */
    public PageResult<PatrolOrderRespVO> selectLeftPage(PatrolOrderDevicePageReqVO pageReqVO);
    /**
     * 通过设备id获取工单
     * */
     List<PatrolOrderDO> selectLeftList(PatrolOrderDevicePageReqVO pageReqVO);

    /**
     * 定时任务
     * */
    public void updatePatrolOrderByJob();

    List<PatrolOrderDO> getOrderListNeedRemind();

}
