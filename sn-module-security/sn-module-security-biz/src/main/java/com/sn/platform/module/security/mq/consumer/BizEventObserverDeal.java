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

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/12/28 19:00
 */
@Component
@Slf4j
public class BizEventObserverDeal implements EventObserver, InitializingBean {

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    private EventSubject subject;

    public BizEventObserverDeal(EventSubject subject) {
        this.subject = subject;
        this.subject.registerObserver(this, MessageTypeEnum.BIZ_MESSAGE);
    }

    public BizEventObserverDeal() {
    }

    @Override
    @Deprecated
    public void onSecurityEvent(EventSecurityMessage event) {
//        if (event != null && event.getMessageType().getCode().equals(MessageTypeEnum.BIZ_MESSAGE.getCode())) {
//            BizDataChangeEvent createReqVO = JSON.parseObject(event.getPayload(), BizDataChangeEvent.class);
//            long startTime = System.currentTimeMillis();
//            eventPublisher.publishEvent(createReqVO);
//            // 结束时间
//            long endTime = System.currentTimeMillis();
//            log.error("BIZ数据批量处理 执行时长：{} 毫秒", (endTime - startTime));
//        }
    }

    @Override
    public void onEvent(EventMessage eventMessage) {

    }

    @Override
    public void afterPropertiesSet() throws Exception {

    }
}
