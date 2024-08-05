package com.sn.platform.module.cockpit.service.bim;


import cn.hutool.json.JSONObject;

/**
 * @author ZHH
 * @description BIM-厂区概览service
 * @date 2024/5/13 10:09
 */
public interface BimFactoryOverViewService {

    /**
     * 设备信息
     * @return
     */
    JSONObject getDeviceData(Integer type, String deviceCode) throws IllegalAccessException;
}
