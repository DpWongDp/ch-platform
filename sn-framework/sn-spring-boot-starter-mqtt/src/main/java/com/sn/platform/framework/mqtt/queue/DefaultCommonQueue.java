package com.sn.platform.framework.mqtt.queue;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * {@link DefaultCommonQueue},缺省的通用队列
 * @author ：liDongMing
 */
@Component
public class DefaultCommonQueue extends AbstractCommonQueue{

    private final Map<String, LinkedBlockingQueue<Object>> queueMap = new HashMap<>();

    @Override
    protected LinkedBlockingQueue<Object> getCacheQueueMap(String queueName) {
        if(null == queueMap.get(queueName)) {
            LinkedBlockingQueue<Object> queue = new LinkedBlockingQueue<>();
            queueMap.put(queueName,queue);
        }
        return queueMap.get(queueName);
    }
}
