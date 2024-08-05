package com.sn.platform.module.assets.service.eventalarm;

import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmChildTypeRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmStatisticsRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmTrendAlarmRespVO;

import java.util.List;

public interface EventDeviceAlarmService {

    /**
     * 告警类型分布(饼状图)
     *
     * @param dateType day/week/month/year
     * @param deviceCode 设备编号
     * @return
     */
    List<EventAlarmChildTypeRespVO> statisticalAlarmTypes(String dateType, String deviceCode);
    /**
     * 告警趋势图
     *
     * @param dateType day/week/month/year
     * @param deviceCode 设备编号
     * @return
     */
    EventAlarmTrendAlarmRespVO trendAlarmChart(String dateType, String deviceCode);
    /**
     * 告警统计
     *
     * @param deviceCode 设备编号
     * @return
     */
    List<EventAlarmStatisticsRespVO> alarmStatistics(String deviceCode);
}
