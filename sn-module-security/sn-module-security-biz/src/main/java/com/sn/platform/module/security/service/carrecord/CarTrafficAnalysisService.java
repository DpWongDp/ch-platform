package com.sn.platform.module.security.service.carrecord;

import com.sn.platform.framework.common.pojo.echarts.Echarts;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author ZhangHH
 * @Date 2022/3/23
 */
public interface CarTrafficAnalysisService {

    /**
     * 查询月人员流量统计
     * @return
     */
    //进场
    List<Map<String, Object>> getEntranceByMonth();


    List<HashMap<String, Object>> getCarTrafficByType(String[] internalCarTypes, String[] temporaryCarTypes,String updateTime);
    //出场
    List<Map<String, Object>> getDepartureByMonth(String startTime, String endTime);


    /**
     * 查询周人员流量统计
     * @return
     */
    //进场
    List<Map<String, Object>> getEntranceByWeek();
    //出场
    List<Map<String, Object>> getDepartureByWeek(String startTime, String endTime);

    /**
     * 查询日车流量统计--进场
     * @return
     */
    List<Map<String, Object>> getEntranceByDay(String startTime,
                                               String endTime);
    /**
     * 查询日车流量统计--出场
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return
     */
    List<Map<String, Object>> getDepartureByDay(String startTime, String endTime);


    /**
     * 统计今日累计车流量(环比)
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    Map<String, Object> getCarTrafficByToday(String startTime, String endTime);


    /**
     * 统计本月累计车流量(环比)
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    Map<String, Object> statisticsFlowByMonth(String startTime, String endTime);

    /**
     * 统计本周累计车流量(环比)
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    Map<String, Object> statisticsFlowByWeek(String startTime, String endTime);


    /**
     * 统计本年累计车流量(环比)
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    Map<String, Object> statisticsFlowByYear(String startTime, String endTime);

    /**
     * 统计当天在园车辆,及在园不同类型车辆数 - 大屏接口
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    Map<String, Object> countCarInThePark(String startTime, String endTime);

    Echarts vehicleAccessStatistics(Date startTime, Date endTime, int interval);

    List<Map<String, Object>> getCarTypeTrafficByDay();
    List<Map<String, Object>> getCarTypeTrafficByWeek();
    List<Map<String, Object>> getCarTypeTrafficByMonth();

    List<Map<String, Object>> getCarTypeTrafficByYear();

    /**
     * <h2>根据参数类型获取当天的车辆数量</h2>
     * @param vehicleOut 是否出场 0-进场，1-出场
     * @return
     */
    int statisticsByTimeAndVehicleOut(int vehicleOut);
}
