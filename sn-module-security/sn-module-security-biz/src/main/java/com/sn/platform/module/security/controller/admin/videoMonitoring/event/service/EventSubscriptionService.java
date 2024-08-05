package com.sn.platform.module.security.controller.admin.videoMonitoring.event.service;

import com.sn.platform.framework.common.pojo.CommonResult;

/**
 * 事件订阅
 * @author ZHH
 * @date 2023/8/1
 */

public interface EventSubscriptionService {


    /**
     * 按事件类型订阅事件
     * @param eventType 事件类型编码
     * @param callbackUrl 回调地址
     * @throws Exception
     */
    void eventSubByTypes(String eventType, String callbackUrl) throws Exception;


    /**
     * 按事件类型取消订阅
     * @param eventType
     * @throws Exception
     */
    void cancelSubByEventTypes(String eventType) throws Exception;



    /**
     * 查询事件订阅信息
     * @param eventType
     * @return
     */
    CommonResult findEventSubInfo(String eventType);



}
