package com.sn.platform.module.building.service.meeting;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DevicePageReqDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceStatisticsRespDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.building.controller.admin.meeting.vo.MeetingOverviewRespVO;
import com.sn.platform.module.building.controller.admin.meeting.vo.MeetingPageReqVO;
import com.sn.platform.module.building.controller.admin.meeting.vo.MeetingRespVO;
import com.sn.platform.module.building.controller.admin.meeting.vo.MeetingSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.meeting.MeetingDO;
import com.sn.platform.module.building.dal.dataobject.meetingdevice.MeetingDeviceDO;
import com.sn.platform.module.building.dal.dataobject.meetingorder.MeetingOrderDO;
import com.sn.platform.module.building.dal.mysql.meeting.MeetingMapper;
import com.sn.platform.module.building.dal.mysql.meetingdevice.MeetingDeviceMapper;
import com.sn.platform.module.building.dal.mysql.meetingorder.MeetingOrderMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.MEETING_NOT_EXISTS;

/**
 * 会议室信息管理 Service 实现类
 *
 * @author ZHH
 */
@Service
@Validated
public class MeetingServiceImpl implements MeetingService {

    @Resource
    private MeetingMapper meetingMapper;

    @Resource
    private MeetingOrderMapper meetingOrderMapper;

    @Resource
    private MeetingDeviceMapper deviceMapper;

    @Resource
    private SpaceApi spaceApi;

    @Resource
    private DeviceApi deviceApi;

    @Override
    public Long createMeeting(MeetingSaveReqVO createReqVO) {
        // 插入
        MeetingDO meeting = BeanUtils.toBean(createReqVO, MeetingDO.class);
        meetingMapper.insert(meeting);
        // 返回
        return meeting.getId();
    }

    @Override
    public void updateMeeting(MeetingSaveReqVO updateReqVO) {
        // 校验存在
        validateMeetingExists(updateReqVO.getId());
        // 更新
        MeetingDO updateObj = BeanUtils.toBean(updateReqVO, MeetingDO.class);
        meetingMapper.updateById(updateObj);
    }

    @Override
    public void deleteMeeting(Long id) {
        // 校验存在
        validateMeetingExists(id);
        // 删除
        meetingMapper.deleteById(id);
    }

    private void validateMeetingExists(Long id) {
        if (meetingMapper.selectById(id) == null) {
            throw exception(MEETING_NOT_EXISTS);
        }
    }

    @Override
    public MeetingDO getMeeting(Long id) {
        return meetingMapper.selectById(id);
    }

    @Override
    public PageResult<MeetingRespVO> getMeetingPage(MeetingPageReqVO pageReqVO) {
        List<MeetingRespVO> respVOS = new ArrayList<>();
        List<MeetingRespVO> resultList;
        // 2025年5月15日：只取状态为启用的会议室
        pageReqVO.setStatus(1);
        List<MeetingDO> meetingList = meetingMapper.selectList(pageReqVO);
        List<String> existSpaceIds = new ArrayList<>();
        if (pageReqVO.getLocationId() != null) {
            List<SpaceRespDTO> spaceData = spaceApi.getTree(pageReqVO.getLocationId()).getCheckedData();
            getTreeAllIds(existSpaceIds, spaceData);
        }
        resultList = BeanUtils.toBean(meetingList, MeetingRespVO.class);
        Date now = new Date();
        for (MeetingRespVO meetingDO : resultList) {
            boolean space = existSpaceIds.stream().anyMatch(spaceId -> spaceId.equals(meetingDO.getLocationId()));
            if (pageReqVO.getLocationId() == null || space || meetingDO.getLocationId().equals(pageReqVO.getLocationId())) {
                LambdaQueryWrapperX<MeetingOrderDO> meetingOrderDOLambdaQueryWrapperX = new LambdaQueryWrapperX<MeetingOrderDO>()
                        .eq(MeetingOrderDO::getMeetingId, meetingDO.getId());
                List<MeetingOrderDO> meetingOrderDOS = meetingOrderMapper.selectList(meetingOrderDOLambdaQueryWrapperX);
                int during = 0;
                int booked = 0;
                if (CollUtil.isNotEmpty(meetingOrderDOS)) {
                    for (MeetingOrderDO orderDO : meetingOrderDOS) {
                        if (orderDO.getEndTime().compareTo(now) >= 0 && orderDO.getStartTime().compareTo(now) <= 0) {
                            // 会议中
                            during ++;
                        }else {
                            if (orderDO.getStartTime().compareTo(now) > 0) {
                                // 已预约
                                booked ++;
                            }
                        }
                    }
                    if (during > 0) {
                        meetingDO.setUseStatus("会议中");
                    }else {
                        if (booked > 0) {
                            meetingDO.setUseStatus("已预约");
                        }else {
                            meetingDO.setUseStatus("空闲中");
                        }
                    }
                }else {
                    //空闲
                    meetingDO.setUseStatus("空闲中");
                }
                respVOS.add(meetingDO);
            }
        }
        PageResult<MeetingRespVO> pageResult = PageResult.empty();
        pageResult.setList(respVOS);
        pageResult.setTotal((long) respVOS.size());
        return pageResult;
    }

    /**
     * 获取树的所有区域Id
     * @param existSpaceIds 区域Ids
     * @param spaceData 待取树
     */
    private void getTreeAllIds(List<String> existSpaceIds, List<SpaceRespDTO> spaceData){
        for (SpaceRespDTO spaceRespDTO : spaceData) {
            if(CollUtil.isNotEmpty(spaceRespDTO.getChildren())){
                getTreeAllIds(existSpaceIds, spaceRespDTO.getChildren());
            }
            existSpaceIds.add(String.valueOf(spaceRespDTO.getId()));
        }
    }

    @Override
    public MeetingOverviewRespVO getMeetingOverview(MeetingPageReqVO pageReqVO) {
        MeetingOverviewRespVO respVO = new MeetingOverviewRespVO();
        respVO.setBooked(0);
        respVO.setDuring(0);
        respVO.setIdle(0);
        respVO.setTotal(0);
        List<MeetingDO> meetingDOS = meetingMapper.selectList();
        Date now = new Date();
        for (MeetingDO meetingOrderDO : meetingDOS) {
            LambdaQueryWrapperX<MeetingOrderDO> meetingOrderDOLambdaQueryWrapperX = new LambdaQueryWrapperX<MeetingOrderDO>()
                    .eq(MeetingOrderDO::getMeetingId, meetingOrderDO.getId());
            List<MeetingOrderDO> meetingOrderDOS = meetingOrderMapper.selectList(meetingOrderDOLambdaQueryWrapperX);
            int during = 0;
            int booked = 0;
            if (CollUtil.isNotEmpty(meetingOrderDOS)) {
                for (MeetingOrderDO orderDO : meetingOrderDOS) {
                    if (orderDO.getEndTime().compareTo(now) >= 0 && orderDO.getStartTime().compareTo(now) <= 0) {
                        // 会议中
                        during ++;
                    }else {
                        if (orderDO.getStartTime().compareTo(now) > 0) {
                            // 已预约
                            booked ++;
                        }
                    }
                }
                if (during > 0) {
                    respVO.setDuring(respVO.getDuring() + 1);
                }else {
                    if (booked > 0) {
                        respVO.setBooked(respVO.getBooked() + 1);
                    }else {
                        respVO.setIdle(respVO.getIdle() + 1);
                    }
                }
            }else {
                //空闲
                respVO.setIdle(respVO.getIdle() + 1);
            }
        }
        respVO.setTotal(respVO.getBooked() + respVO.getDuring() + respVO.getIdle());
        return respVO;
    }

    @Override
    public PageResult<DeviceRespDTO> getDeviceListBatch(DevicePageReqDTO pageVO) {
        List<MeetingDeviceDO> meetingDeviceDOS = deviceMapper.selectList();
        List<String> deviceList = meetingDeviceDOS.stream().map(MeetingDeviceDO::getDeviceId).distinct().toList();
        pageVO.setDeviceIdList(deviceList);
        return deviceApi.getDeviceListBatch(pageVO).getCheckedData();
    }

    @Override
    public DeviceStatisticsRespDTO countDeviceState(DevicePageReqDTO pageVO) {
        List<MeetingDeviceDO> meetingDeviceDOS = deviceMapper.selectList();
        List<String> deviceList = meetingDeviceDOS.stream().map(MeetingDeviceDO::getDeviceId).distinct().toList();
        pageVO.setDeviceIdList(deviceList);
        return deviceApi.countDeviceState(pageVO).getCheckedData();
    }

}