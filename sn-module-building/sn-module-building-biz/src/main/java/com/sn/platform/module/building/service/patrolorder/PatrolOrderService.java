package com.sn.platform.module.building.service.patrolorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.*;
import com.sn.platform.module.building.dal.dataobject.patrolorder.PatrolOrderDO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 资产巡更工单 Service 接口
 *
 * @author 顺德农商行
 */
public interface PatrolOrderService {

    /**
     * 创建资产巡更工单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolOrder(@Valid PatrolOrderSaveReqVO createReqVO);

    /**
     * 创建资产巡更工单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolData(@Valid PatrolOrderSaveReqVO createReqVO);
    /**
     * 更新资产巡更工单
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolOrder(@Valid PatrolOrderSaveReqVO updateReqVO);

    /**
     * 删除资产巡更工单
     *
     * @param id 编号
     */
    void deletePatrolOrder(Long id);

    /**
     * 获得资产巡更工单
     *
     * @param id 编号
     * @return 资产巡更工单
     */
    PatrolOrderDO getPatrolOrder(Long id);

    /**
     * 获得资产巡更工单分页
     *
     * @param pageReqVO 分页查询
     * @return 资产巡更工单分页
     */
    PageResult<PatrolOrderDO> getPatrolOrderPage(PatrolOrderPageReqVO pageReqVO);

    /**
     * 获得资产巡更工单分页
     *
     * @param pageReqVO 分页查询
     * @return 资产巡更工单分页
     */
    PageResult<PatrolOrderDO> getMyPatrolOrderPage(PatrolOrderPageReqVO pageReqVO);
    /**
     * 获得资产巡更工单-我的巡更
     *
     * @param pageReqVO 分页查询
     * @return 资产巡更工单我的巡更
     */
    List<PatrolOrderReportRespVO> getMyPatrolOrderList(PatrolOrderListReqVO pageReqVO);
    /**
     * 获得资产巡更工单报告分页
     * @param pageReqVO  分页查询
     * @return 资产巡更工单分页
     */
    PageResult<PatrolOrderReportRespVO> getPatrolOrderNumPage(@Valid PatrolOrderPageReqVO pageReqVO);
    /**
     * 获得资产巡更工单报告列表
     * @param pageReqVO  分页查询
     * @return 资产巡更工单列表
     */
    List<PatrolOrderReportRespVO> getPatrolOrderNumList(@Valid PatrolOrderListReqVO pageReqVO);

    /**
     * 取消巡更工单
     * @param pageReqVO  分页查询
     * @return 资产巡更工单分页
     */
    Boolean cancelOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO);
    /**
     * 取消巡更工单
     * @param pageReqVO  分页查询
     * @return 资产巡更工单分页
     */
    Boolean dispatchTransferOrder(@Valid  PatrolOrderSaveReqVO createReqVO) ;

    Boolean transferOrder(@Valid PatrolOrderSaveReqVO createReqVO);
    /**
     * 取消巡更工单
     * @param pageReqVO  分页查询
     * @return 资产巡更工单分页
     */
    String handlerMaintenance(@RequestBody PatrolOrderHandleReqVO handleReqVO) ;
    /**
     * 获得巡更记录分页-根据资产id
     * @param pageReqVO  分页查询
     * @return 资产巡更工单分页
     */
    PageResult<PatrolOrderDO> getPatrolOrderAccountPage(@Valid PatrolOrderPageReqVO pageReqVO);

    /**
     * 获得资产巡更工单列表
     *
     * @param
     * @return 资产巡更工单分页
     */
    List<PatrolOrderDO> getPatrolOrderList(PatrolOrderPageReqVO pageReqVO);
    /**
     * 处理巡更开始按钮
     * @param
     * @return 处理巡更开始按钮
     */
    Boolean handlerStartsOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO);

    /**
     * 根据工单id获取到设备状态的统计
     * @param id
     * @return
     */
    PatrolOrderStatisticsRespVO getPatrolOrderAccountStatistics(@RequestParam("id") Long id);
    /**
     * 提交巡更报告
     * @param pageReqVO  分页查询
     * @return 资产巡更工单分页
     */
    String handlerPatrolReport(@RequestBody PatrolOrderHandleReqVO handleReqVO) ;

    /**
     * 处理超时未完成的工单
     */
    void handlerCompleted();
}