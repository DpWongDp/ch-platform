package com.sn.platform.framework.mqtt.queue;

import java.util.concurrent.LinkedBlockingQueue;

/**
 * {@link CommonQueue},通用队列服务
 *
 * @author ：liDongMing
 */
public interface CommonQueue {
    /**
     * 获取队列对象
     * @param queueName {@link String},队列名称
     * @return {@link },队列
     */
    LinkedBlockingQueue<Object> getCommonQueue(String queueName);
}
