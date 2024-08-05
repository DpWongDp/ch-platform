package com.sn.platform.framework.event.core;

import com.sn.platform.framework.mq.rocketmq.message.EventMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public interface IMessageConsumer {
    Logger logger = LoggerFactory.getLogger(IMessageConsumer.class);

    void message(EventMessage message);
}
