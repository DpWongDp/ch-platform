package com.sn.platform.module.security.mq.consumer.handler.bizStrategy;

import com.sn.platform.module.assets.api.driver.event.BizDataChangeEvent;

import java.util.List;

public interface BizDataStrategy {

    /**
     * 具体实现入库逻辑
     */
    void execute(BizDataChangeEvent event);

    String getDeviceType();

    void executeBatch(List<BizDataChangeEvent> v);
}
