package com.sn.platform.module.security.service.alarmorder;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderHandleReqVO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderRespVO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmorder.AlarmOrderDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 告警工单 Service 接口
 *
 * @author 京广超管
 */
public interface AlarmOrderService extends IService<AlarmOrderDO> {

    /**
     * 创建告警工单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAlarmOrder(@Valid AlarmOrderSaveReqVO createReqVO);

    /**
     * 更新告警工单
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmOrder(@Valid AlarmOrderSaveReqVO updateReqVO);

    /**
     * 审批告警工单流程
     * @param reqVO 审批信息
     * @return 结果
     */
    Boolean approve(@Valid AlarmOrderHandleReqVO reqVO);

    /**
     * 删除告警工单
     *
     * @param id 编号
     */
    void deleteAlarmOrder(String id);

    /**
     * 获得告警工单
     *
     * @param id 编号
     * @return 告警工单
     */
    AlarmOrderRespVO getAlarmOrder(String id);

    /**
    * 获得所有告警工单列表
    *
    * @param pageReqVO 查询参数
    * @return 所有告警工单列表
    */
    List<AlarmOrderDO> getAllAlarmOrderList(AlarmOrderPageReqVO pageReqVO);

    /**
     * 获得告警工单分页
     *
     * @param pageReqVO 分页查询
     * @return 告警工单分页
     */
    PageResult<AlarmOrderDO> getAlarmOrderPage(AlarmOrderPageReqVO pageReqVO);

    /**
     * 获得所有未完成的告警工单
     *
     * @return 告警工单列表
     */
    List<AlarmOrderDO> getUnfinishedAlarmOrderList();

}