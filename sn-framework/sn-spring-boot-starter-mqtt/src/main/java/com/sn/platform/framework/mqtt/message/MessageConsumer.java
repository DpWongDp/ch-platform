package com.sn.platform.framework.mqtt.message;

import com.sn.platform.framework.mqtt.api.MqttMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * {@link MessageConsumer},消息消费者
 * @author ：liDongMing
 */
public class MessageConsumer<T extends MqttMessage> extends Thread {

    private Logger logger = LoggerFactory.getLogger(MessageConsumer.class);

    private LinkedBlockingQueue<MessageEntity> queue;

    private T message;

    //volatile标记
    private volatile boolean stop = false;

    private ExecutorService executor;

    public MessageConsumer(T message) {
        this.message = message;
        this.queue = new LinkedBlockingQueue<>();

        ThreadFactory threadFactory = new ThreadFactory() {
            private AtomicInteger count = new AtomicInteger(1);

            @Override
            public Thread newThread(Runnable r) {
                Thread result = new Thread(r);
                result.setName("MessageConsumer - MqttClientId:" +
                        " - count:" + count.getAndIncrement());
                return result;
            }
        };

        this.executor = new ThreadPoolExecutor(
                5,
                40,
                0L,
                TimeUnit.MILLISECONDS,
                new LinkedBlockingQueue<>(),
                threadFactory,
                new ThreadPoolExecutor.AbortPolicy()
        );

        /**
         * 开启线程
         */
        this.start();
    }

    public boolean offer(MessageEntity entry) {
        return this.queue.offer(entry);
    }

    public void stopThread() {
        stop = true;
    }

    @Override
    public void run() {
        while (!stop) {

            try {
                final MessageEntity message = this.queue.take();
                executor.execute(() -> {
                    try {
                        this.message.onMessage(message.getTopic(), message.getMessage());
                    } catch (Exception e) {
                        if (logger.isErrorEnabled()) {
                            logger.error(e.getMessage(), e);
                        }
                    }
                });
            } catch (Throwable e) {
                if (logger.isErrorEnabled()) {
                    logger.error(e.getMessage(), e);
                }
            }
        }

    }

}
