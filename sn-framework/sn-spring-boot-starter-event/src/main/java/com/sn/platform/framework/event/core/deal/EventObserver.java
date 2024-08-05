package com.sn.platform.framework.event.core.deal;

import com.sn.platform.framework.mq.rocketmq.message.EventMessage;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/12/28 18:48
 */
public interface EventObserver {
    void onSecurityEvent(EventSecurityMessage eventMessage);
    void onEvent(EventMessage eventMessage);
}
