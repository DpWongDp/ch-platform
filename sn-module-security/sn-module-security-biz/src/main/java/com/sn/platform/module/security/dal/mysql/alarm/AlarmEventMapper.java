package com.sn.platform.module.security.dal.mysql.alarm;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.api.security.dto.EventAlarmChildTypeRespDTO;
import com.sn.platform.module.security.api.security.dto.EventAlarmPointCountDTO;
import com.sn.platform.module.security.api.security.dto.SecurityDeviceAlarmDTO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventExportReqVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventGroupShowVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventPageReqVO;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmInfoCountVO;
import com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 安全管理告警 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface AlarmEventMapper extends BaseMapperX<AlarmEventDO> {

    default PageResult<AlarmEventDO> selectPage(AlarmEventPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AlarmEventDO>()
                .betweenIfPresent(AlarmEventDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(AlarmEventDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(AlarmEventDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(AlarmEventDO::getEventCode, reqVO.getEventCode())
                .eqIfPresent(AlarmEventDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(AlarmEventDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(AlarmEventDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AlarmEventDO::getIsOrder, reqVO.getIsOrder())
                .eqIfPresent(AlarmEventDO::getIsFalse, reqVO.getIsFalse())
                .eqIfPresent(AlarmEventDO::getHandlerId, reqVO.getHandlerId())
                .betweenIfPresent(AlarmEventDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(AlarmEventDO::getHandleResult, reqVO.getHandleResult())
                .eqIfPresent(AlarmEventDO::getAlarmAddress, reqVO.getAlarmAddress())
                .eqIfPresent(AlarmEventDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(AlarmEventDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(AlarmEventDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eqIfPresent(AlarmEventDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(AlarmEventDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(AlarmEventDO::getHandlePhoto, reqVO.getHandlePhoto())
                .eqIfPresent(AlarmEventDO::getFlowId, reqVO.getFlowId())
                .eqIfPresent(AlarmEventDO::getOrderCode, reqVO.getOrderCode())
                .eqIfPresent(AlarmEventDO::getOrderType, reqVO.getOrderType())
                .likeIfPresent(AlarmEventDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(AlarmEventDO::getHandleUrl, reqVO.getHandleUrl())
                .eqIfPresent(AlarmEventDO::getVideoBackUrl, reqVO.getVideoBackUrl())
                .eqIfPresent(AlarmEventDO::getDeviceNameEn, reqVO.getDeviceNameEn())
                .eqIfPresent(AlarmEventDO::getDealType, reqVO.getDealType())
                .eqIfPresent(AlarmEventDO::getDevicePlace, reqVO.getDevicePlace())
                .likeIfPresent(AlarmEventDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(AlarmEventDO::getDevicePlaceId, reqVO.getDevicePlaceId())
                .eqIfPresent(AlarmEventDO::getId, reqVO.getId())
                .likeIfPresent(AlarmEventDO::getDeAlarmType, reqVO.getDeAlarmType())
                .eqIfPresent(AlarmEventDO::getDtConfirm, reqVO.getDtConfirm())
                .eqIfPresent(AlarmEventDO::getPlatConfirm, reqVO.getPlatConfirm())
                .likeIfPresent(AlarmEventDO::getDeAlarmType, reqVO.getDeAlarmType())
                .orderByDesc(AlarmEventDO::getId));
    }

    default List<AlarmEventDO> selectList(AlarmEventExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AlarmEventDO>()
                .betweenIfPresent(AlarmEventDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(AlarmEventDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(AlarmEventDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(AlarmEventDO::getEventCode, reqVO.getEventCode())
                .eqIfPresent(AlarmEventDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(AlarmEventDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(AlarmEventDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AlarmEventDO::getIsOrder, reqVO.getIsOrder())
                .eqIfPresent(AlarmEventDO::getIsFalse, reqVO.getIsFalse())
                .eqIfPresent(AlarmEventDO::getHandlerId, reqVO.getHandlerId())
                .betweenIfPresent(AlarmEventDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(AlarmEventDO::getHandleResult, reqVO.getHandleResult())
                .eqIfPresent(AlarmEventDO::getAlarmAddress, reqVO.getAlarmAddress())
                .eqIfPresent(AlarmEventDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(AlarmEventDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(AlarmEventDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eqIfPresent(AlarmEventDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(AlarmEventDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(AlarmEventDO::getHandlePhoto, reqVO.getHandlePhoto())
                .eqIfPresent(AlarmEventDO::getFlowId, reqVO.getFlowId())
                .eqIfPresent(AlarmEventDO::getOrderCode, reqVO.getOrderCode())
                .eqIfPresent(AlarmEventDO::getOrderType, reqVO.getOrderType())
                .likeIfPresent(AlarmEventDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(AlarmEventDO::getHandleUrl, reqVO.getHandleUrl())
                .eqIfPresent(AlarmEventDO::getVideoBackUrl, reqVO.getVideoBackUrl())
                .eqIfPresent(AlarmEventDO::getDeviceNameEn, reqVO.getDeviceNameEn())
                .eqIfPresent(AlarmEventDO::getDealType, reqVO.getDealType())
                .eqIfPresent(AlarmEventDO::getDevicePlace, reqVO.getDevicePlace())
                .likeIfPresent(AlarmEventDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(AlarmEventDO::getDevicePlaceId, reqVO.getDevicePlaceId())
                .eqIfPresent(AlarmEventDO::getDtConfirm, reqVO.getDtConfirm())
                .eqIfPresent(AlarmEventDO::getPlatConfirm, reqVO.getPlatConfirm())
                .likeIfPresent(AlarmEventDO::getDeAlarmType, reqVO.getDeAlarmType())
                .orderByDesc(AlarmEventDO::getId));
    }

    Map<String, Object> thisDayAlarmNum(@Param("orderType") Integer orderType);

    List<AlarmEventGroupShowVO> selectTotalByTimeSpan(@Param("orderType") Integer orderType,@Param("startTime")String startTime, @Param("endTime")String endTime);

    AlarmEventGroupShowVO selectTotalByTime(@Param("orderType") Integer orderType,@Param("name") String name,@Param("startTime")String startTime, @Param("endTime")String endTime);

    AlarmEventGroupShowVO selectTotalCountByTime(@Param("orderType") Integer orderType,@Param("name") String name,@Param("startTime")String startTime, @Param("endTime")String endTime);

    List<Map<String, Object>> thisDayAlarmNumByType(@Param("orderType") Integer orderType);

    /**
     * 根据时间返回我发起的事件个数统计
     *
     * @author ZHH
     */
    List<Map<String, Object>> statisticsAlarmByDateCount(@Param("type") Integer type, @Param("userId") Long userId, @Param("startTime") LocalDateTime startTime, @Param("endTime")  LocalDateTime endTime, @Param("statusCodes") String statusCodes, @Param("orderType") String orderType);

    /**
     * 根据时间返回我发起的事件个数统计(已处理)
     *
     * @author ZHH
     */
    List<Map<String, Object>> statisticsAlarmByDateDealCount(@Param("type") Integer type, @Param("userId") Long userId, @Param("startTime") LocalDateTime startTime, @Param("endTime")  LocalDateTime endTime, @Param("statusCodes") String statusCodes, @Param("orderType") String orderType);

    List<Map<String, Object>> getAlarmNumByTypeTime(@Param("orderType") Integer orderType, @Param("time") LocalDateTime time);

    AlarmInfoCountVO getAlarmInfoCount(@Param("vo") AlarmEventPageReqVO pageVO);

    /**
     * 根据时间参数和设备code查询告警中子类型列表
     * @param startTime
     * @param endTime
     * @param deviceCode
     * @return
     */
    List<String> selectChildTypeByDevice(@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime,@Param("deviceCode") String deviceCode);
    /**
     * 设备统计-饼图-统计近日,周,月,年告警日志(饼图)
     * @return
     */
    List<EventAlarmChildTypeRespDTO> selectMapByChildType(@Param("vo")SecurityDeviceAlarmDTO securityDeviceAlarmDTO);

    List<Map<String, Object>> getAlarmByTypeAndTime(@Param("orderType") Integer orderType, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime, Integer alarmType);
    /**
     * 获取低碳工厂-环境监测-重点设备房-近一月告警概览
     * @return
     */
    EventAlarmPointCountDTO recentThirtyAlarmNum(@Param("spaceId") String spaceId);

    /**
     * 根据时间参数、区域和告警类型统计告警记录
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param parentId 房建或者洞库的区域id
     * @param alarmType 告警类型
     * @return 告警记录统计结果
     */
    List<Map<String, Object>> analysisAlarmOrder(@Param(value = "startTime") String startTime,
                                           @Param(value = "endTime") String endTime,
                                           @Param(value = "parentId") String parentId,
                                           @Param(value = "alarmType") String alarmType);

    /**
     * 根据时间参数、区域和告警类型统计各个时间段的告警记录
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param deviceLocationCode 区域编号
     * @param alarmType 告警类型
     * @return 告警记录统计结果
     */
    Map<String, Object> countAlarmStatistics(@Param(value = "startTime") String startTime,
                                                 @Param(value = "endTime") String endTime,
                                                 @Param(value = "deviceLocationCode") String deviceLocationCode,
                                                 @Param(value = "alarmType") String alarmType,
                                                 @Param(value = "categoryCode") String categoryCode);

    /**
     * 根据时间参数、区域和告警类型统计告警记录
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param deviceLocationCode 区域编号
     * @param alarmType 告警类型
     * @return 告警记录统计结果
     */
    List<Map<String, Object>> analysisAnNormalAlarmTrend(@Param(value = "startTime") String startTime,
                                                 @Param(value = "endTime") String endTime,
                                                 @Param(value = "deviceLocationCode") String deviceLocationCode,
                                                 @Param(value = "alarmType") String alarmType);
}
