package com.sn.platform.module.security.mq.consumer;

import com.sn.platform.framework.event.core.deal.EventObserver;
import com.sn.platform.framework.event.core.deal.EventSubject;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventMessage;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
@Component
@Slf4j
public class AlarmEventObserverDeal implements EventObserver, InitializingBean {

    private EventSubject subject;

    @Autowired
    private  ApplicationEventPublisher eventPublisher;

    public AlarmEventObserverDeal(EventSubject subject) {
        this.subject = subject;
        this.subject.registerObserver(this, MessageTypeEnum.EVENT_MESSAGE);
    }

    public AlarmEventObserverDeal() {
    }

    @Override
    public void onEvent(EventMessage eventMessage) {

    }

    @Deprecated
    @Override
    public void onSecurityEvent(EventSecurityMessage event) {
//        if (event != null && event.getMessageType().getCode().equals(MessageTypeEnum.EVENT_MESSAGE.getCode())) {
//            AlarmDataEvent createReqVO = JSON.parseObject(event.getPayload(), AlarmDataEvent.class);
//            long startTime = System.currentTimeMillis();
//            // 安全告警数据解析处理
//            eventPublisher.publishEvent(createReqVO);
//            // 结束时间
//            long endTime = System.currentTimeMillis();
//            log.error("Event数据批量处理：{} 执行时长：{} 毫秒", createReqVO.toString(), (endTime - startTime));
//        }
    }

    @Override
    public void afterPropertiesSet() throws Exception {

    }
}
