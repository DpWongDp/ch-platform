package com.sn.platform.module.building.service.meetingorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderPageReqVO;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderRespVO;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.meeting.MeetingDO;
import com.sn.platform.module.building.dal.dataobject.meetingorder.MeetingOrderDO;
import com.sn.platform.module.building.dal.mysql.meeting.MeetingMapper;
import com.sn.platform.module.building.dal.mysql.meetingorder.MeetingOrderMapper;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.ORDER_IS_BOOK;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.ORDER_NOT_EXISTS;

/**
 * 会议室预约 Service 实现类
 *
 * @author ZHH
 */
@Service
@Validated
public class MeetingOrderServiceImpl implements MeetingOrderService {

    @Resource
    private MeetingOrderMapper orderMapper;
    @Resource
    private MeetingMapper meetingMapper;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Long createOrder(MeetingOrderSaveReqVO createReqVO) {
        // 插入
        MeetingOrderDO order = BeanUtils.toBean(createReqVO, MeetingOrderDO.class);
        AdminUserRespDTO data = adminUserApi.getUser(Long.valueOf(createReqVO.getAppointmentPersonId())).getData();
        order.setMobile(data!=null?data.getMobile():null);
        checkRepeat(createReqVO);
        orderMapper.insert(order);
        // 返回
        return order.getId();
    }

    private void checkRepeat(MeetingOrderSaveReqVO createReqVO) {
        MeetingOrderPageReqVO meetingOrderPageReqVO = new MeetingOrderPageReqVO();
        meetingOrderPageReqVO.setMeetingId(createReqVO.getMeetingId());
        List<MeetingOrderDO> meetingOrderDOS = orderMapper.selectList(meetingOrderPageReqVO);
        if (meetingOrderDOS.size() > 0) {
            for (MeetingOrderDO meetingOrderDO : meetingOrderDOS) {
                Boolean check = checkTimesHasOverlap(meetingOrderDO.getStartTime(), meetingOrderDO.getEndTime(), createReqVO.getStartTime(), createReqVO.getEndTime());
                if(Objects.nonNull(createReqVO.getId())){
                    if (check && !createReqVO.getId().equals(meetingOrderDO.getId())) {
                        throw exception(ORDER_IS_BOOK);
                    }
                }else {
                    if(check){
                        throw exception(ORDER_IS_BOOK);
                    }
                }
            }
        }
    }

    /**
     * 判断两个时间范围是否有交集
     *
     * @param dynaStartTime  比较时间段开始时间
     * @param dynaEndTime    比较时间段结束时间
     * @param fixedStartTime 参考时间段开始时间
     * @param fixedEndTime   参考时间段结束时间
     * @return
     */
    public static Boolean checkTimesHasOverlap(Date dynaStartTime, Date dynaEndTime, Date fixedStartTime, Date fixedEndTime) {
        if(((dynaStartTime.getTime() >= fixedStartTime.getTime() && dynaStartTime.getTime() <= fixedEndTime.getTime()) || (dynaEndTime.getTime() >= fixedStartTime.getTime() && dynaEndTime.getTime() <= fixedEndTime.getTime()))
                || (((fixedStartTime.getTime() >= dynaStartTime.getTime() && fixedStartTime.getTime() <= dynaEndTime.getTime()) || (fixedStartTime.getTime() >= dynaStartTime.getTime() && fixedEndTime.getTime() <= dynaEndTime.getTime())))){
            if((dynaStartTime.getTime() == fixedEndTime.getTime() && fixedStartTime.getTime() != dynaEndTime.getTime()) || (dynaStartTime.getTime() != fixedEndTime.getTime() && fixedStartTime.getTime() == dynaEndTime.getTime())){
                return false;
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void updateOrder(MeetingOrderSaveReqVO updateReqVO) {
        // 校验存在
        validateOrderExists(updateReqVO.getId());
        // 更新
        MeetingOrderDO updateObj = BeanUtils.toBean(updateReqVO, MeetingOrderDO.class);
        AdminUserRespDTO data = adminUserApi.getUser(Long.valueOf(updateReqVO.getAppointmentPersonId())).getData();
        updateObj.setMobile(data!=null?data.getMobile():null);
        checkRepeat(updateReqVO);
        orderMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrder(Long id) {
        // 校验存在
        validateOrderExists(id);
        // 删除
        orderMapper.deleteById(id);
    }

    private void validateOrderExists(Long id) {
        if (orderMapper.selectById(id) == null) {
            throw exception(ORDER_NOT_EXISTS);
        }
    }

    @Override
    public MeetingOrderRespVO getOrder(Long id) {
        MeetingOrderRespVO respVO = new MeetingOrderRespVO();
        MeetingOrderDO meetingOrderDO = orderMapper.selectById(id);
        Date now = new Date();
        respVO = BeanUtils.toBean(meetingOrderDO, MeetingOrderRespVO.class);
        MeetingDO meetingDO = meetingMapper.selectOne(MeetingDO::getId, respVO.getMeetingId());
        if (meetingDO != null) {
            respVO.setLocationId(meetingDO.getLocationId());
            respVO.setAppointmentStatus(1);
            if (respVO.getStartTime().compareTo(now) > 0) {
                // 已预约
                respVO.setAppointmentStatus(0);
            }
            if (respVO.getEndTime().compareTo(now) < 0) {
                // 已结束
                respVO.setAppointmentStatus(2);
            }
        }
        return respVO;
    }

    /**
     * 获得会议室预约分页
     * @param pageReqVO 分页查询
     * @return
     */
    @Override
    public PageResult<MeetingOrderRespVO> getOrderPage(MeetingOrderPageReqVO pageReqVO) {
        PageResult<MeetingOrderRespVO> result = new PageResult<>();
        PageResult<MeetingOrderDO> meetingOrderDOPageResult = orderMapper.selectPage(pageReqVO);
        result =  BeanUtils.toBean(meetingOrderDOPageResult, MeetingOrderRespVO.class);
        List<MeetingOrderRespVO> list = result.getList();
        List<MeetingOrderRespVO> resultList = new ArrayList<>();
        Date now = new Date();
        if (result.getList().size() > 0) {
            for (MeetingOrderRespVO meetingOrderRespVO : list) {
                MeetingDO meetingDO = meetingMapper.selectOne(MeetingDO::getId, meetingOrderRespVO.getMeetingId());
                if (meetingDO != null) {
                    meetingOrderRespVO.setLocationId(meetingDO.getLocationId());
                    meetingOrderRespVO.setAppointmentStatus(1);
                    if (meetingOrderRespVO.getStartTime().compareTo(now) > 0) {
                        // 已预约
                        meetingOrderRespVO.setAppointmentStatus(0);
                    }
                    if (meetingOrderRespVO.getEndTime().compareTo(now) < 0) {
                        // 已结束
                        meetingOrderRespVO.setAppointmentStatus(2);
                    }
                    if (pageReqVO.getStartTime() != null && pageReqVO.getStartTime().length > 0) {
                        Boolean check = filterTimesHasOverlap(meetingOrderRespVO.getStartTime(), meetingOrderRespVO.getEndTime(), pageReqVO.getStartTime()[0], pageReqVO.getStartTime()[1]);
                        if(check){
                            resultList.add(meetingOrderRespVO);
                        }
                    }else {
                        resultList.add(meetingOrderRespVO);
                    }
                }
            }
        }
        result.setList(resultList);
        return result;
    }
    /**
     * 判断两个时间范围是否有交集
     *
     * @param dynaStartTime  比较时间段开始时间
     * @param dynaEndTime    比较时间段结束时间
     * @param fixedStartTime 参考时间段开始时间
     * @param fixedEndTime   参考时间段结束时间
     * @return
     */
    public static Boolean filterTimesHasOverlap(Date dynaStartTime, Date dynaEndTime, Date fixedStartTime, Date fixedEndTime) {
        if(((dynaStartTime.getTime() >= fixedStartTime.getTime() && dynaStartTime.getTime() <= fixedEndTime.getTime()) || (dynaEndTime.getTime() >= fixedStartTime.getTime() && dynaEndTime.getTime() <= fixedEndTime.getTime()))
                || (((fixedStartTime.getTime() >= dynaStartTime.getTime() && fixedStartTime.getTime() <= dynaEndTime.getTime()) || (fixedStartTime.getTime() >= dynaStartTime.getTime() && fixedEndTime.getTime() <= dynaEndTime.getTime())))){
            return true;
        } else {
            return false;
        }
    }
}