package com.sn.platform.module.security.mq.consumer;

import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;
import com.sn.platform.module.assets.api.driver.event.AlarmDataEvent;
import com.sn.platform.module.assets.api.driver.event.BizDataChangeEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

/**
 * @author ZHH
 * @description 安全模块业务数据消费者
 * @date 2024/7/23 11:18
 */
@Slf4j
@Component
public class EventRegisterEventConsumer implements Consumer<EventSecurityMessage> {

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Override
    public void accept(EventSecurityMessage event) {
        // 处理安全告警数据
        dealSecurityEvent(event);
        // 处理业务数据（过车通行记录）告警数据
        dealBizEvent(event);
    }

    public void dealSecurityEvent(EventSecurityMessage event) {
        if (event != null && event.getMessageType().getCode().equals(MessageTypeEnum.EVENT_MESSAGE.getCode())) {
            AlarmDataEvent createReqVO = JSON.parseObject(event.getPayload(), AlarmDataEvent.class);
            long startTime = System.currentTimeMillis();
            // 安全告警数据解析处理
            eventPublisher.publishEvent(createReqVO);
            // 结束时间
            long endTime = System.currentTimeMillis();
            log.error("Event数据批量处理：{} 执行时长：{} 毫秒", createReqVO.toString(), (endTime - startTime));
        }
    }

    public void dealBizEvent(EventSecurityMessage event) {
        if (event != null && event.getMessageType().getCode().equals(MessageTypeEnum.BIZ_MESSAGE.getCode())) {
            BizDataChangeEvent createReqVO = JSON.parseObject(event.getPayload(), BizDataChangeEvent.class);
            long startTime = System.currentTimeMillis();
            eventPublisher.publishEvent(createReqVO);
            // 结束时间
            long endTime = System.currentTimeMillis();
            log.error("BIZ数据批量处理 执行时长：{} 毫秒", (endTime - startTime));
        }
    }

}
