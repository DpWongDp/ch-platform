package com.sn.platform.module.security.mq.consumer;

import cn.hutool.core.bean.BeanUtil;
import com.sn.platform.module.security.controller.admin.alarm.vo.AlarmEventCreateReqVO;
import com.sn.platform.module.security.mq.message.event.EventInsertMessage;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * 告警事件处理类
 * @author LLD
 * @date 2024/1/31
 */
@Slf4j
@Component
public class AlarmEventInfoHandler {

    @Resource
    private AlarmEventService alarmEventService;

    /**
     * 推送考核到事件中心
     * @param event
     */
    @Async
    @EventListener
    public void pushToEvent(EventInsertMessage event) throws InterruptedException {
        Thread.sleep(3000);
        AlarmEventCreateReqVO insert = new AlarmEventCreateReqVO();
        BeanUtil.copyProperties(event, insert);
        // 推送到事件中心
        alarmEventService.createAlarmEvent(insert);
    }
}
