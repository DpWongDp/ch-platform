package com.sn.platform.module.security.dal.mysql.cartrafficanalysis;

import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @Author ZhangHH
 * @Date 2022/3/23
 */
@Mapper
public interface CarTrafficAnalysisMapper extends BaseMapperX<CarRecordDO> {

    /**
     * 统计时间段内入场车辆数量
     *
     * @param startTime
     * @param endTime
     * @return
     */
    BigDecimal countInCarNum(@Param("startTime") String startTime, @Param("endTime") String endTime);

//    /**
//     * 统计车辆实时态势统计
//     *
//     * @return
//     */
//    CarsRealTimeCountVO carsRealTimeToCount();

    /**
     * 查询年度人员流量统计
     *
     * @param startTime
     * @param endTime
     * @return
     */
    //进场
    List<Map<String, Object>> getEntranceByYear(@Param("startTime") String startTime, @Param("endTime") String endTime);

    //出场
    List<Map<String, Object>> getDepartureByYear(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    //进场
    List<Map<String, Object>> getEntranceByMonth(@Param("startTime") String startTime, @Param("endTime") String endTime);

    //出场
    List<Map<String, Object>> getDepartureByMonth(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    //进场
    List<Map<String, Object>> getEntranceByWeek(@Param("startTime") String startTime, @Param("endTime") String endTime);

    //出场
    List<Map<String, Object>> getDepartureByWeek(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询日人员流量统计
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    //进场
    List<Map<String, Object>> getEntranceByDay(@Param("startTime") String startTime, @Param("endTime") String endTime);

    //出场
    List<Map<String, Object>> getDepartureByDay(@Param("startTime") String startTime, @Param("endTime") String endTime);


    /**
     * 按时间统计累计驶入车流量(环比)
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    int statisticsInFlowByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);


    /**
     * 按时间统计累计驶出车流量(环比)
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    int statisticsOutFlowByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 按时间和类型统计车辆数量
     *
     * @param startTime  开始时间
     * @param endTime    结束时间
     * @param vehicleOut 是否出场 0-进场，1-出场
     * @return
     */
    int statisticsByTimeAndVehicleOut(@Param("startTime") String startTime, @Param("endTime") String endTime, @Param("vehicleOut") int vehicleOut);

    /**
     * 统计当天在园车辆,及在园不同类型车辆数 - 大屏接口
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    Map<String, Object> countCarInThePark(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<Map<String, Object>> getByDay(@Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("unEntry") Boolean unEntry, @Param("interval") int interval);

    Map<String, Object> getCarTrafficByType(@Param("array") String[] array, @Param("updateTime") String updateTime);

    List<Map<String, Object>> getCarTypeTrafficByDay(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<Map<String, Object>> getCarTypeTrafficByHour(@Param("startTime") String startTime, @Param("endTime") String endTime);

    Map<String, Object> getCarTypeTrafficByMonth(@Param("startTime") String startTime, @Param("endTime") String endTime);
}
