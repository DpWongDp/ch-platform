package com.sn.platform.module.assets.service.eventalarm;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.*;
import com.sn.platform.module.assets.dal.dataobject.eventalarm.EventAlarmDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 设备管理告警 Service 接口
 *
 * @author tester11
 */
public interface EventAlarmService {

    /**
     * 创建设备管理告警
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createEventAlarm(@Valid EventAlarmCreateReqVO createReqVO);

    /**
     * 更新设备管理告警
     *
     * @param updateReqVO 更新信息
     */
    void updateEventAlarm(@Valid EventAlarmUpdateReqVO updateReqVO);

    /**
     * 删除设备管理告警
     *
     * @param id 编号
     */
    void deleteEventAlarm(String id);

    /**
    * 批量删除设备管理告警
    * @param ids ids
    */
    void deleteBatchEventAlarm(Set<String> ids);

    /**
     * 获得设备管理告警
     *
     * @param id 编号
     * @return 设备管理告警
     */
    EventAlarmDO getEventAlarm(String id);

    /**
     * 获得设备管理告警列表
     *
     * @param ids 编号
     * @return 设备管理告警列表
     */
    List<EventAlarmDO> getEventAlarmList(Collection<String> ids);

    /**
     * 获得设备管理告警分页
     *
     * @param pageReqVO 分页查询
     * @return 设备管理告警分页
     */
    PageResult<EventAlarmDO> getEventAlarmPage(EventAlarmPageReqVO pageReqVO);

    /**
     * 获得设备管理告警列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备管理告警列表
     */
    List<EventAlarmDO> getEventAlarmList(EventAlarmExportReqVO exportReqVO);


    /**
    * 获得所有设备管理告警列表
    *
    * @return 设备管理告警列表
    */
    List<EventAlarmDO> getAllEventAlarmList();
    /**
     * 获得设备告警筛选
     *
     * @return 设备告警筛选实体类
     */
    EventAlarmCountRespVO  getEventAlarmInfo(EventAlarmExportReqVO exportReqVO);
    /**
     * 设备告警-告警工单统计(按照工单状态)饼图
     */
    List<EventAlarmMapByStatusRespVO> eventAlarmStatusStatistics( String dateType);
    /**
     * 设备告警-近一年的告警分类统计(按照设备code)
     */
    List<EventAlarmDateRespVO> eventAlarmDeviceStatistics(  String deviceCode);
    /**
     *   设备告警-报警告警情况统计
     */
    Map<String,Object> eventAlarmTypeStatistics(  String dateType);


      void   createEventAlarmOrderFlowPath(EventAlarmCreateReqVO createReqVO);



    void  headerEventAlarmOrderFlowPath(EventAlarmUpdateReqVO updateReqVO);


    void  distributionEventAlarmOrderFlowPath( Long orderId, Long userId, String procTaskId);

    /**
     * 获得设备管理告警分页
     *
     * @param pageReqVO 分页查询
     * @return 设备管理告警分页
     */
    PageResult<EventAlarmDO> getEventAlarmPageByLeft(EventAlarmProcessPageReqVO pageReqVO);

    /**
    * 查询设备重点房
    * @param spaceId 空间id
    * @return {@link EventAlarmPointCountRespVO}
    * @author ZHH
    */
    EventAlarmPointCountRespVO pointRoomEventAlarmStatistics(String spaceId);

    List<EventAlarmDO> getCarbonEventAlarmList(EventAlarmProcessReqVO exportReqVO);

    /**
     * 获得设备管理告警分页
     *
     * @param pageVO 分页查询
     * @return 设备管理告警分页
     */
    PageResult<EventAlarmDO> getSpaceCodePage(@Valid EventAlarmSpacePageReqVO pageVO);
}
