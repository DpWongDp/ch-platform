package com.sn.platform.module.security.service.alarm;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.api.security.dto.*;
import com.sn.platform.module.security.controller.admin.alarm.vo.*;
import com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO;
import com.sn.platform.module.security.mq.message.event.EventAlarmSendMessage;
import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 安全管理告警 Service 接口
 *
 * @author ZhangHH
 */
public interface AlarmEventService extends IService<AlarmEventDO> {

    /**
     * 创建安全管理告警
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAlarmEvent(@Valid AlarmEventCreateReqVO createReqVO);

    /**
     * 更新安全管理告警
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmEvent(@Valid AlarmEventDealReqVO updateReqVO);
    /**
     * 更新安全管理告警
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmEventData(@Valid AlarmEventWebUpdateDataReqVO updateReqVO);

    /**
     * 删除安全管理告警
     *
     * @param id 编号
     */
    void deleteAlarmEvent(String id);

    /**
     * 获得安全管理告警
     *
     * @param id 编号
     * @return 安全管理告警
     */
    AlarmEventDO getAlarmEvent(String id);

    /**
     * 获得安全管理告警列表
     *
     * @param ids 编号
     * @return 安全管理告警列表
     */
    List<AlarmEventDO> getAlarmEventList(Collection<String> ids);

    /**
     * 获得安全管理告警分页
     *
     * @param pageReqVO 分页查询
     * @return 安全管理告警分页
     */
    PageResult<AlarmEventDO> getAlarmEventPage(AlarmEventPageReqVO pageReqVO);

    /**
     * 获得安全管理告警列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全管理告警列表
     */
    List<AlarmEventDO> getAlarmEventList(AlarmEventExportReqVO exportReqVO);

    /**
     * 批量创建安全管理告警
     *
     * @param createReqVO 创建信息
     */
    void createAlarmEventBatch(@Valid List<AlarmEventCreateReqVO> createReqVO);

    /**
     * 批量更新安全管理告警
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmEventBatch(@Valid List<AlarmEventUpdateReqVO> updateReqVO);

    /**
     * 批量删除安全管理告警
     *
     * @param ids 编号
     */
    void deleteAlarmEventBatch(String ids);

    Map<String, Object> analysisTodayAlarm(Integer orderType);

    Map<Integer, Object> analysisWeekTopPlace(Integer orderType);

    AlarmEventGroupShowVO selectTotalByTime(Integer orderType,String name,String startTime, String endTime);

    List<AlarmEventGroupShowVO> countTotalByTimeSpan(Integer orderType,String startTime, String endTime);

    /**
    * 统计近日，月，年事件个数统计
    * @param userId 用户id
	* @param dateType month/week/year
	* @param orderType 参考order_type
    * @return {@link List<AlarmCountRespVO>}
    * @author ZHH
    */
    List<AlarmCountRespVO> statisticsCountAlarmDate(Long userId, String dateType, String orderType);

    List<Map<String, Object>> getAiAlarmCount(LocalDateTime time);

    AlarmInfoCountVO getAlarmInfoCount(AlarmEventPageReqVO pageVO);

    void sendEventBusinessMessage(EventAlarmBusinessCreateDTO dto);

    void updateBusiness(EventAlarmSendMessage message);

    void updateYthAlarmEventData(AlarmEventYthUpdateDataReqVO updateReqVO);

    /**
     * 通过设备code和时间段统计告警工单数量
     * @param securityDeviceAlarmDTO 条件类
     * @return 告警工单数量
     */
    Long getAlarmByTimeAndDeviceCode(SecurityDeviceAlarmDTO securityDeviceAlarmDTO);
    /**
     * 根据时间参数和设备code查询告警中子类型列表
     * @return
     */
    List<String> countChildTypeByDevice(SecurityDeviceAlarmDTO securityDeviceAlarmDTO);
    /**
     * 设备统计-饼图-统计近日,周,月,年告警日志(饼图)
     * @return
     */
    List<EventAlarmChildTypeRespDTO> countMapByChildType(SecurityDeviceAlarmDTO securityDeviceAlarmDTO);

    List<Map<String, Object>> analysisSecurityAlarmTypeCount(LocalDateTime time, LocalDateTime endTime);

    List<Map<String, Object>> analysisThisYearAlarm(Integer alarmType, String time, String endTime);

    EventAlarmPointCountDTO  countroomAlarmStatistics(SecurityDeviceAlarmDTO securityDeviceAlarmDTO);

    /**
     * 根据时间参数和区域类型统计告警记录
     * @param reqDTO 查询条件类
     * @return 告警记录统计
     */
    List<Map<String, Object>>  analysisAlarmOrder(BimAlarmQueryReqDTO reqDTO);

    Map<String, Object> countAlarmStatistics(BimAlarmQueryReqDTO reqDTO);

    /**
     * 统计该年的告警趋势
     * @param reqDTO 查询条件类
     * @return 告警趋势
     */
    List<Map<String, Object>>  abnormalAlarmTrend(BimAlarmQueryReqDTO reqDTO);
}
