package com.sn.platform.module.building.service.meetingdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.meetingdevice.vo.MeetingDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.meetingdevice.vo.MeetingDeviceRespVO;
import com.sn.platform.module.building.controller.admin.meetingdevice.vo.MeetingDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.meetingdevice.MeetingDeviceDO;
import jakarta.validation.Valid;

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