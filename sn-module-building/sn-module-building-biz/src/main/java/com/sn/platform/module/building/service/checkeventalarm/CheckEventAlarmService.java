package com.sn.platform.module.building.service.checkeventalarm;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.checkeventalarm.vo.CheckEventAlarmPageReqVO;
import com.sn.platform.module.building.controller.admin.checkeventalarm.vo.CheckEventAlarmSaveReqVO;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkeventalarm.CheckEventAlarmDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 盘点告警信息管理 Service 接口
 *
 * @author 管理员
 */
public interface CheckEventAlarmService {

    /**
     * 创建盘点告警信息管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCheckEventAlarm(@Valid CheckEventAlarmSaveReqVO createReqVO);

    /**
     * 更新盘点告警信息管理
     *
     * @param updateReqVO 更新信息
     */
    void updateCheckEventAlarm(@Valid CheckEventAlarmSaveReqVO updateReqVO);

    /**
     * 删除盘点告警信息管理
     *
     * @param id 编号
     */
    void deleteCheckEventAlarm(Long id);

    /**
     * 获得盘点告警信息管理
     *
     * @param id 编号
     * @return 盘点告警信息管理
     */
    CheckEventAlarmDO getCheckEventAlarm(Long id);

    /**
     * 获得盘点告警信息管理分页
     *
     * @param pageReqVO 分页查询
     * @return 盘点告警信息管理分页
     */
    PageResult<CheckEventAlarmDO> getCheckEventAlarmPage(CheckEventAlarmPageReqVO pageReqVO);
    /**
     * 盘点告警信息管理-处理按钮
     * @param updateReqVO 分页查询
     * @return 盘点告警信息管理分页
     */
    void updateCheckEventAlarmStatus(EventAlarmSaveReqVO updateReqVO);
    /**
     * 获得盘点告警信息管理列表
     *
     * @param pageReqVO 分页查询
     * @return 盘点告警信息管理列表
     */
    List<CheckEventAlarmDO> getCheckEventAlarmList(CheckEventAlarmPageReqVO pageReqVO);
}