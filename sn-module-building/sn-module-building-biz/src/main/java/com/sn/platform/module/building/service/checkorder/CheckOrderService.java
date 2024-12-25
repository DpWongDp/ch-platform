package com.sn.platform.module.building.service.checkorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderHandleRespVO;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderPageReqVO;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderSaveReqVO;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.PatrolOrderSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkorder.CheckOrderDO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * 资产盘点工单 Service 接口
 *
 * @author 顺德农商行
 */
public interface CheckOrderService {

    /**
     * 创建资产盘点工单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCheckOrder(@Valid CheckOrderSaveReqVO createReqVO);

    public Long createCheckData(CheckOrderSaveReqVO createReqVO);
    /**
     * 更新资产盘点工单
     *
     * @param updateReqVO 更新信息
     */
    void updateCheckOrder(@Valid CheckOrderSaveReqVO updateReqVO);

    /**
     * 删除资产盘点工单
     *
     * @param id 编号
     */
    void deleteCheckOrder(Long id);

    /**
     * 获得资产盘点工单
     *
     * @param id 编号
     * @return 资产盘点工单
     */
    CheckOrderDO getCheckOrder(Long id);

    /**
     * 获得资产盘点工单分页
     *
     * @param pageReqVO 分页查询
     * @return 资产盘点工单分页
     */
    PageResult<CheckOrderDO> getCheckOrderPage(CheckOrderPageReqVO pageReqVO);
    /**
     * 获得资产盘点工单分页
     *
     * @param pageReqVO 分页查询
     * @return 资产盘点工单分页
     */
    PageResult<CheckOrderDO> getMyCheckOrderPage(CheckOrderPageReqVO pageReqVO);
    /**
     * 取消巡更工单
     * @param
     * @return 资产巡更工单分页
     */
    Boolean cancelOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO);
    /**
     * 派发巡更工单
     * @param
     * @return 资产巡更工单分页
     */
    Boolean dispatchTransferOrder(@Valid  PatrolOrderSaveReqVO createReqVO) ;

    /**
     * 转单
     * @param createReqVO
     * @return
     */
    Boolean transferOrder(@Valid PatrolOrderSaveReqVO createReqVO);
    /**
     * 处理巡更工单
     * @param
     * @return 资产巡更工单分页
     */
    String handlerMaintenance(@RequestBody CheckOrderHandleRespVO handleReqVO);
    /**
     * 获得盘点记录分页-根据资产编号
     * @param
     * @return 资产巡更工单分页
     */
    PageResult<CheckOrderDO> getPatrolOrderAccountPage(@Valid CheckOrderPageReqVO pageReqVO);

    /**
     * 暂停服务
     * @param createReqVO
     * @return
     */
    Boolean suspendOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO);
    /**
     * 恢复服务
     * @param createReqVO
     * @return
     */
    Boolean recoveryOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO);

    /**
     * 批量批量暂停
     * @param createReqVO
     * @return
     */
    Boolean suspendBatchOrder(@Valid @RequestBody List<PatrolOrderSaveReqVO> createReqVO);
    /**
     * 批量恢复
     * @param createReqVO
     * @return
     */
    Boolean recoveryBatchOrder(@Valid @RequestBody List<PatrolOrderSaveReqVO> createReqVO);
    /**
     * 批量取消工单
     * @param createReqVO
     * @return
     */
    Boolean cancelBatchOrder(@Valid @RequestBody List<PatrolOrderSaveReqVO> createReqVO);
    /**
     * 开始处理工单状态
     * @param handleReqVO
     * @return
     */
    String handlerStatusOrder(@RequestBody CheckOrderHandleRespVO handleReqVO);

    //将巡更工单未开始-待处理
    void updatePatrolOrderStatus();
    /**
     * 处理超时未完成的工单
     * @param
     * @return
     */
    void handlerCompleted();
}