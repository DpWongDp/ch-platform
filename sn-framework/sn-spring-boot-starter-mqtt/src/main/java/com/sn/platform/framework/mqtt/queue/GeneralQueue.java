package com.sn.platform.framework.mqtt.queue;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * {@link GeneralQueue},
 *
 * @author ：liDongMing
 */
public class GeneralQueue {

    private final Map<String, LinkedBlockingQueue<Object>> queueMap = new HashMap<>();

    public LinkedBlockingQueue<Object> getCommonQueue(String queueName) {
        return this.getCacheQueueMap(queueName);
    }

    private LinkedBlockingQueue<Object> getCacheQueueMap(String queueName) {
        if(null == queueMap.get(queueName)) {
            LinkedBlockingQueue<Object> queue = new LinkedBlockingQueue<>();
            queueMap.put(queueName,queue);
        }
        return queueMap.get(queueName);
    }
}
