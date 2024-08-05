package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;

import java.util.List;

/**
 * @author LLD
 * @date 2024/1/12
 */
public interface BimMachineDeviceService {

    /**
     * 获取设备运行状态数据
     * @return 统计结果
     */
    List<JSONObject> getDeviceOperation();

    /**
     * 设备分类统计
     * @return 统计结果
     */
    List<List<Object>> getDeviceCategoryCount();
    /**
     * 设备重要作业
     * @return 统计结果
     */
    JSONArray getDeviceJobStatistics();
    /**
     * 设备区域统计
     * @return 统计结果
     */
    List<JSONObject>  getDeviceSpaceStatistics();

}
