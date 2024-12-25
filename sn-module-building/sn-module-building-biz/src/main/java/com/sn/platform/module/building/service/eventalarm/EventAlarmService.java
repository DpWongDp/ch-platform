package com.sn.platform.module.building.service.eventalarm;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmPageReqVO;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.eventalarm.EventAlarmDO;
import jakarta.validation.Valid;

/**
 * 资产类型信息管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface EventAlarmService {

    /**
     * 创建资产类型信息管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEventAlarm(@Valid EventAlarmSaveReqVO createReqVO);

    /**
     * 更新资产类型信息管理
     *
     * @param updateReqVO 更新信息
     */
    void updateEventAlarm(@Valid EventAlarmSaveReqVO updateReqVO);

    /**
     * 删除资产类型信息管理
     *
     * @param id 编号
     */
    void deleteEventAlarm(Long id);

    /**
     * 获得资产类型信息管理
     *
     * @param id 编号
     * @return 资产类型信息管理
     */
    EventAlarmDO getEventAlarm(Long id);

    /**
     * 获得资产类型信息管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产类型信息管理分页
     */
    PageResult<EventAlarmDO> getEventAlarmPage(EventAlarmPageReqVO pageReqVO);

    /**
     * 获得资产类型告警信息中资产关联的摄像头设备管理
     *
     * @param
     * @return 资产类型信息管理分页
     */
    EventAlarmDO getDeviceEventAlarm(Long id);
    /**
     * 更新资产类型信息管理-状态
     *
     * @param updateReqVO 更新信息
     */
    void updateEventAlarmStatus(@Valid EventAlarmSaveReqVO updateReqVO);
}