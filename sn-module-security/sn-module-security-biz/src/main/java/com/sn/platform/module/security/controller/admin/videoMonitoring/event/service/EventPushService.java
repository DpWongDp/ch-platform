package com.sn.platform.module.security.controller.admin.videoMonitoring.event.service;

import com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.EventVO;

/**
 * @author ZHH
 * @date 2023/8/4
 */
public interface EventPushService {

    /**
     * 接收区域入侵告警事件
     *
     * @param eventVo
     */
    void intrusionEvent(EventVO eventVo);

    /**
     * 接收重点人员事件
     *
     * @param eventVo
     */
    void keyPersonEvent(EventVO eventVo);
//    void keyPersonEvent(Map map);


    /**
     * 接收监控点离线告警事件
     *
     * @param eventVo
     */
    void monitoringPointOfflineEvent(EventVO eventVo);

    /**
     * 接收门禁事件
     *
     * @param eventVo
     */
    void doorEvent(EventVO eventVo);

    /**
     * 接收访客事件
     *
     * @param eventVo
     */
    void visitorEvent(EventVO eventVo);

    /**
     * 接收停车场事件
     *
     * @param eventVo
     */
    void parkingEvent(EventVO eventVo);
}
