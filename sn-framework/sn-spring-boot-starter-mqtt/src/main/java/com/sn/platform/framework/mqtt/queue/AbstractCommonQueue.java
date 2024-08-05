package com.sn.platform.framework.mqtt.queue;

import java.util.concurrent.LinkedBlockingQueue;

/**
 * {@link AbstractCommonQueue},抽象的通用队列
 * @author ：liDongMing
 */
public abstract class AbstractCommonQueue implements CommonQueue {

    @Override
    public LinkedBlockingQueue<Object> getCommonQueue(String queueName) {
        return this.getCacheQueueMap(queueName);
    }

    /**
     * 获取缓存队列对象
     * @param queueName {@link String},队列名称
     * @return {@link LinkedBlockingQueue},缓存的队列
     */
    protected abstract LinkedBlockingQueue<Object> getCacheQueueMap(String queueName);
}
