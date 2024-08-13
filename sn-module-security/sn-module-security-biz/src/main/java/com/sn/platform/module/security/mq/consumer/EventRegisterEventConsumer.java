package com.sn.platform.module.security.mq.consumer;

import cn.hutool.json.JSONUtil;
import com.alibaba.excel.util.StringUtils;
import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;
import com.sn.platform.module.assets.api.driver.event.AlarmDataEvent;
import com.sn.platform.module.assets.api.driver.event.AlarmDataEventData;
import com.sn.platform.module.assets.api.driver.event.BizDataChangeDataEvent;
import com.sn.platform.module.assets.api.driver.event.BizDataChangeEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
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
            if (StringUtils.isNotBlank(event.getPayload())) {
                try {
                    AlarmDataEventData data = JSONUtil.toBean(event.getPayload(), AlarmDataEventData.class);
                    AlarmDataEvent createReqVO = AlarmDataEvent.of(data);
                    BeanUtils.copyProperties(data, createReqVO);
                    // 安全告警数据解析处理
                    eventPublisher.publishEvent(createReqVO);
                }catch (Throwable e){
                    log.error("EVENT数据批量处理失败", e);
                }
            }
        }
    }

    public void dealBizEvent(EventSecurityMessage event) {
        if (event != null && event.getMessageType().getCode().equals(MessageTypeEnum.BIZ_MESSAGE.getCode())) {
            if (StringUtils.isNotBlank(event.getPayload())) {
                try {
                    BizDataChangeDataEvent data = JSONUtil.toBean(event.getPayload(), BizDataChangeDataEvent.class);
                    BizDataChangeEvent createReqVO = BizDataChangeEvent.of(data);
                    BeanUtils.copyProperties(data, createReqVO);
                    // 业务数据数据解析处理
                    eventPublisher.publishEvent(createReqVO);
                }catch (ClassCastException e){
                    log.error("BIZ数据批量处理失败", e);
                }
            }
        }
    }

}
