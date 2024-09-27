package com.sn.platform.module.meeting.service.meetingdevice;

import java.util.*;
import jakarta.validation.*;
import com.sn.platform.module.meeting.controller.admin.meetingdevice.vo.*;
import com.sn.platform.module.meeting.dal.dataobject.meetingdevice.MeetingDeviceDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;

/**
 * 会议室设备绑定关系 Service 接口
 *
 * @author ZHH
 */
public interface MeetingDeviceService {

    /**
     * 创建会议室设备绑定关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDevice(@Valid MeetingDeviceSaveReqVO createReqVO);

    /**
     * 更新会议室设备绑定关系
     *
     * @param updateReqVO 更新信息
     */
    void updateDevice(@Valid MeetingDeviceSaveReqVO updateReqVO);

    /**
     * 删除会议室设备绑定关系
     *
     * @param delete 编号
     */
    void deleteDevice(MeetingDeviceSaveReqVO delete);

    /**
     * 获得会议室设备绑定关系
     *
     * @param id 编号
     * @return 会议室设备绑定关系
     */
    MeetingDeviceDO getDevice(Long id);

    /**
     * 获得会议室设备绑定关系分页
     *
     * @param pageReqVO 分页查询
     * @return 会议室设备绑定关系分页
     */
    PageResult<MeetingDeviceRespVO> getDevicePage(MeetingDevicePageReqVO pageReqVO);

}