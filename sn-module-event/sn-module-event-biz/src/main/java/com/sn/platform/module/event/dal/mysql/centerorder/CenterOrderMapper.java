package com.sn.platform.module.event.dal.mysql.centerorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.event.controller.admin.centerorder.vo.CenterOrderExportReqVO;
import com.sn.platform.module.event.controller.admin.centerorder.vo.CenterOrderPageReqVO;
import com.sn.platform.module.event.dal.dataobject.centerorder.CenterOrderDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 事件中心 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface CenterOrderMapper extends BaseMapperX<CenterOrderDO> {

    default PageResult<CenterOrderDO> selectPage(CenterOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CenterOrderDO>()
                .betweenIfPresent(CenterOrderDO::getEventTime, reqVO.getEventTime())
                .eqIfPresent(CenterOrderDO::getEventType, reqVO.getEventType())
                .eqIfPresent(CenterOrderDO::getEventCode, reqVO.getEventCode())
                .eqIfPresent(CenterOrderDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CenterOrderDO::getOriginId, reqVO.getOriginId())
                .betweenIfPresent(CenterOrderDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(CenterOrderDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(CenterOrderDO::getOriginDeptId, reqVO.getOriginDeptId())
                .orderByDesc(CenterOrderDO::getId));
    }

    default List<CenterOrderDO> selectList(CenterOrderExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CenterOrderDO>()
                .betweenIfPresent(CenterOrderDO::getEventTime, reqVO.getEventTime())
                .eqIfPresent(CenterOrderDO::getEventType, reqVO.getEventType())
                .eqIfPresent(CenterOrderDO::getEventCode, reqVO.getEventCode())
                .eqIfPresent(CenterOrderDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CenterOrderDO::getOriginId, reqVO.getOriginId())
                .betweenIfPresent(CenterOrderDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(CenterOrderDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(CenterOrderDO::getOriginDeptId, reqVO.getOriginDeptId())
                .orderByDesc(CenterOrderDO::getId));
    }
    List<Map<String, Object>> statisticsEventByDate(@Param("userId") Long userId, @Param("startTime") String startTime,@Param("endTime")  String endTime, @Param("eventType") Integer eventType);

    /**
     * 返回近一年数据
     *
     */
    List<Map<String, Object>> countByEventPastTwelveMonth();

    /**
     * 返回近30天数据
     */
    List<Map<String, Object>> countByEventPastThirtyDay();

    /**
     * 返回近7天数据
     */
    List<Map<String, Object>> countByEventPastSevenDay();

    /**
     * 根据时间返回我发起的事件个数统计
     *
     * @author ZHH
     */
    List<Map<String, Object>> statisticsEventByDateCount(@Param("type") Integer type, @Param("userId") Long userId,  @Param("startTime")  LocalDateTime startTime,@Param("endTime")  LocalDateTime endTime, @Param("statusCodes") String statusCodes);

    /**
     * 返回事件类型统计
     *
     * @author ZHH
     */
    List<Map<String, Object>> statisticsEventTypeByDate(@Param("userId") Long userId, @Param("startTime") String startTime, @Param("endTime") String endTime, @Param("statusCodes") String statusCodes);

    /**
     * <h2>根据时间段获取所有待办</h2>
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param statusCodes 事件类状态
     * @param eventType 事件类型
     * @return 所有待办数量
     */
    BigDecimal selectTotalByTimeSpan(@Param("startTime") String startTime, @Param("endTime") String endTime, @Param("statusCodes") String statusCodes , @Param("eventType") Integer eventType);

   /**
     * <h2>查询日均待办/已办/处理中</h2>
     * @param statusCodes 状态
     * @return 所有待办数量
     */
    BigDecimal selectAvgByDay(@Param("statusCodes") String statusCodes);

    /**
     * <h2>（超15日未处理事件）</h2>
     * @return 所有待办数量
     */
    BigDecimal countTotalByTimeSpanOver();

    /**
     * <h2>根据时间段获取发起部门前五</h2>
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param eventType 事件类型
     * @return 所有待办数量
     */
    List<Map<String, Object>>  selectTotalByTimeSpanTop(@Param("startTime") String startTime, @Param("endTime") String endTime, @Param("eventType") Integer eventType);
    List<Map<String, Object>>  selectTotalCountByTimeSpanTop(@Param("startTime") String startTime, @Param("endTime") String endTime, @Param("eventType") Integer eventType);
    /**
     * 根据时间和设备编号返回设备告警的事件个数统计
     *
     * @author ZHH
     */
    List<Map<String, Object>> statisticsDeviceEventByDateCount(@Param("type") Integer type,@Param("startTime") String startTime, @Param("endTime") String endTime, @Param("deviceCode") String deviceCode);

}
