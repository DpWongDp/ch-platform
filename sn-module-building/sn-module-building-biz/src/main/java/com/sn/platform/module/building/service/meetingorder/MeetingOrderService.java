package com.sn.platform.module.building.service.meetingorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderPageReqVO;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderRespVO;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderSaveReqVO;
import jakarta.validation.Valid;

/**
 * 会议室预约 Service 接口
 *
 * @author ZHH
 */
public interface MeetingOrderService {

    /**
     * 创建会议室预约
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrder(@Valid MeetingOrderSaveReqVO createReqVO);

    /**
     * 更新会议室预约
     *
     * @param updateReqVO 更新信息
     */
    void updateOrder(@Valid MeetingOrderSaveReqVO updateReqVO);

    /**
     * 删除会议室预约
     *
     * @param id 编号
     */
    void deleteOrder(Long id);

    /**
     * 获得会议室预约
     *
     * @param id 编号
     * @return 会议室预约
     */
    MeetingOrderRespVO getOrder(Long id);

    /**
     * 获得会议室预约分页
     *
     * @param pageReqVO 分页查询
     * @return 会议室预约分页
     */
    PageResult<MeetingOrderRespVO> getOrderPage(MeetingOrderPageReqVO pageReqVO);

}