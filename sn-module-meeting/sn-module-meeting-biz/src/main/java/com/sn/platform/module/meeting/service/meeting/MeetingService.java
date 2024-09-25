package com.sn.platform.module.meeting.service.meeting;

import java.util.*;
import jakarta.validation.*;
import com.sn.platform.module.meeting.controller.admin.meeting.vo.*;
import com.sn.platform.module.meeting.dal.dataobject.meeting.MeetingDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;

/**
 * 会议室信息管理 Service 接口
 *
 * @author ZHH
 */
public interface MeetingService {

    /**
     * 创建会议室信息管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMeeting(@Valid MeetingSaveReqVO createReqVO);

    /**
     * 更新会议室信息管理
     *
     * @param updateReqVO 更新信息
     */
    void updateMeeting(@Valid MeetingSaveReqVO updateReqVO);

    /**
     * 删除会议室信息管理
     *
     * @param id 编号
     */
    void deleteMeeting(Long id);

    /**
     * 获得会议室信息管理
     *
     * @param id 编号
     * @return 会议室信息管理
     */
    MeetingDO getMeeting(Long id);

    /**
     * 获得会议室信息管理分页
     *
     * @param pageReqVO 分页查询
     * @return 会议室信息管理分页
     */
    PageResult<MeetingRespVO> getMeetingPage(MeetingPageReqVO pageReqVO);

    MeetingOverviewRespVO getMeetingOverview(MeetingPageReqVO pageReqVO);
}