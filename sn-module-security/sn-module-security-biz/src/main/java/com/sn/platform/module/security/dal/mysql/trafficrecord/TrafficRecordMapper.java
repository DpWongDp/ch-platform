package com.sn.platform.module.security.dal.mysql.trafficrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordExportReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordPageReqVO;
import com.sn.platform.module.security.dal.dataobject.trafficrecord.TrafficRecordDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 通行记录 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface TrafficRecordMapper extends BaseMapperX<TrafficRecordDO> {

    default PageResult<TrafficRecordDO> selectPage(TrafficRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TrafficRecordDO>()
                .likeIfPresent(TrafficRecordDO::getEventName, reqVO.getEventName())
                .betweenIfPresent(TrafficRecordDO::getEventTime, reqVO.getEventTime())
                .eqIfPresent(TrafficRecordDO::getCrossPlace, reqVO.getCrossPlace())
                .likeIfPresent(TrafficRecordDO::getDoorName, reqVO.getDoorName())
                .likeIfPresent(TrafficRecordDO::getPersonName, reqVO.getPersonName())
                .betweenIfPresent(TrafficRecordDO::getEventDate, reqVO.getEventDate())
                .betweenIfPresent(TrafficRecordDO::getReceiveTime, reqVO.getReceiveTime())
                .eqIfPresent(TrafficRecordDO::getUserType, reqVO.getUserType())
                .eqIfPresent(TrafficRecordDO::getInAndOutType, reqVO.getInAndOutType())
                .eqIfPresent(TrafficRecordDO::getPicUri, reqVO.getPicUri())
                .eqIfPresent(TrafficRecordDO::getPersonDept, reqVO.getPersonDept())
                .eqIfPresent(TrafficRecordDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(TrafficRecordDO::getPersonDeptId, reqVO.getPersonDeptId())
                .isNotNull(true,TrafficRecordDO::getPersonName)
                .orderByDesc(TrafficRecordDO::getEventTime));
    }

    default List<TrafficRecordDO> selectList(TrafficRecordExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TrafficRecordDO>()
                .likeIfPresent(TrafficRecordDO::getEventName, reqVO.getEventName())
                .betweenIfPresent(TrafficRecordDO::getEventTime, reqVO.getEventTime())
                .eqIfPresent(TrafficRecordDO::getCrossPlace, reqVO.getCrossPlace())
                .likeIfPresent(TrafficRecordDO::getDoorName, reqVO.getDoorName())
                .likeIfPresent(TrafficRecordDO::getPersonName, reqVO.getPersonName())
                .betweenIfPresent(TrafficRecordDO::getEventDate, reqVO.getEventDate())
                .betweenIfPresent(TrafficRecordDO::getReceiveTime, reqVO.getReceiveTime())
                .eqIfPresent(TrafficRecordDO::getUserType, reqVO.getUserType())
                .eqIfPresent(TrafficRecordDO::getInAndOutType, reqVO.getInAndOutType())
                .eqIfPresent(TrafficRecordDO::getPicUri, reqVO.getPicUri())
                .eqIfPresent(TrafficRecordDO::getPersonDept, reqVO.getPersonDept())
                .eqIfPresent(TrafficRecordDO::getDeviceId, reqVO.getCrossPlaceId())
                .eqIfPresent(TrafficRecordDO::getPersonDeptId, reqVO.getPersonDeptId())
                .isNotNull(true,TrafficRecordDO::getPersonName)
                .orderByDesc(TrafficRecordDO::getId));
    }

    List<Map<String, Object>> getPersonTrafficByDay(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<Map<String, Object>> getPersonTrafficByYear(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<Map<String, Object>> getPersonTrafficByMonth(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<Map<String, Object>> getPersonTrafficByWeek(@Param("startTime") String startTime, @Param("endTime") String endTime);
    /**
     * （根据年-Echarts）
     * @return
     */
    List<Map<String, Object>> countByPassTypePastTwelveMonth(@Param(value = "inAndOutType") String inAndOutType);

    List<Map<String, Object>> countTrafficStatisticsByTime(@Param("params") Map<String, Object> params);

    /**
     * 获取最新一条门禁事件
     * @return
     */
    TrafficRecordDO getTheLatestData();
}
