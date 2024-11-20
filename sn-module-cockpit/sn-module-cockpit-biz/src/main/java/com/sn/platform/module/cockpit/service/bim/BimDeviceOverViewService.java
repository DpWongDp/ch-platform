package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;

import java.util.List;

/**
 * @author ZHH
 * @description BIM-厂区概览service
 * @date 2024/5/13 10:09
 */
public interface BimDeviceOverViewService {


    /**
    * 设备数量统计
    * @return {@link JSONObject}
    * @author ZHH
    */
    JSONObject getDeviceStatusCount();

    /**
     * 设备分类统计
     * @return {@link JSONObject}
     * @author ZHH
     */
    JSONObject getDeviceTypeCount();

    /**
     * 设备分区统计
     * @return {@link JSONObject}
     * @author ZHH
     */
    JSONObject getDeviceAreaCount();

    /**
     * 重点设备作业
     * @return {@link JSONObject}
     * @author ZHH
     */
    JSONObject getDevicePointCount();

    /**
     * 设备故障告警
     * @return {@link JSONArray}
     * @author ZHH
     */
    JSONArray getDeviceAlarmCount();

    /**
     * ACU运行态势
     * @return {@link List<JSONObject> }
     * @author ZHH
     */
    List<JSONObject> getAcuRunCount();

    /**
    *
    * {
     *     "ACU数量": [
     *         1,
     *         2,
     *         1,
     *         1,
     *         2,
     *         4,
     *         1,
     *         1,
     *         29,
     *         3
     *     ]
     * }
    * @return {@link Object}
    * @author ZHH
    */
    JSONObject getAcuRunSpaceCount();

    
    /**
    * 
    *[
     *     [
     *         "起重设备",
     *         7
     *     ],
     *     [
     *         "切割设备",
     *         2
     *     ],
     *     [
     *         "卷板设备",
     *         2
     *     ],
     *     [
     *         "焊机设备",
     *         2
     *     ],
     *     [
     *         "喷砂设备",
     *         1
     *     ],
     *     [
     *         "喷漆设备",
     *         2
     *     ],
     *     [
     *         "滚轮架",
     *         13
     *     ],
     *     [
     *         "焊接平台",
     *         6
     *     ],
     *     [
     *         "机电设备",
     *         1
     *     ],
     *     [
     *         "传感器",
     *         8
     *     ]
     * ].
    * @return {@link List<List<Object>>}
    * @author ZHH
    */
    List<List<Object>> getAcuRunTypeCount();
}
