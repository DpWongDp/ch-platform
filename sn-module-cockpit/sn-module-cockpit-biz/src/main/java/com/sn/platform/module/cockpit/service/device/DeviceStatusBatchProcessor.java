package com.sn.platform.module.cockpit.service.device;

import com.google.common.util.concurrent.RateLimiter;
import com.sn.platform.framework.common.message.BatchDeviceStatusMessage;
import com.sn.platform.framework.common.message.DeviceStatusMessage;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.SendCallback;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class DeviceStatusBatchProcessor {

    @Autowired
    private RocketMQTemplate rocketMQTemplate;

    // 限流器：每秒最多发送100条消息
    private final RateLimiter rateLimiter = RateLimiter.create(100.0);

    // 消息缓冲区
    private final BlockingQueue<DeviceStatusMessage> messageBuffer = new LinkedBlockingQueue<>(10000);

    // 批量发送配置
    @Value("${device.message.batch-size:50}")
    private int batchSize;

    @Value("${device.message.batch-timeout:3000}")
    private int batchTimeoutMs;

    /**
     * 添加设备状态变更消息（异步批量发送）
     */
    public void addStatusChange(String deviceId, String status) {
        try {
            DeviceStatusMessage message = new DeviceStatusMessage(deviceId, status, System.currentTimeMillis());

            // 使用非阻塞方式放入缓冲区
            boolean offered = messageBuffer.offer(message, 100, TimeUnit.MILLISECONDS);
            if (!offered) {
                log.warn("消息缓冲区已满，丢弃设备状态消息：deviceId={}, status={}", deviceId, status);
            }
        } catch (Exception e) {
            log.error("添加设备状态消息失败：deviceId={}, status={}", deviceId, status, e);
        }
    }

    /**
     * 批量发送任务
     */
    @PostConstruct
    public void startBatchSender() {
        // 启动批量发送线程
        Thread batchSenderThread = new Thread(this::batchSendLoop, "device-batch-sender");
        batchSenderThread.setDaemon(true);
        batchSenderThread.start();

        // 启动定时发送线程（处理小批量超时情况）
        Thread timeoutSenderThread = new Thread(this::timeoutSendLoop, "device-timeout-sender");
        timeoutSenderThread.setDaemon(true);
        timeoutSenderThread.start();
    }

    /**
     * 批量发送循环
     */
    private void batchSendLoop() {
        List<DeviceStatusMessage> batch = new ArrayList<>(batchSize);

        while (true) {
            try {
                // 收集一批消息
                collectBatch(batch);

                if (!batch.isEmpty()) {
                    sendBatch(new ArrayList<>(batch));
                    batch.clear();
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.warn("批量发送线程被中断");
                break;
            } catch (Exception e) {
                log.error("批量发送异常", e);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    /**
     * 收集批量消息
     */
    private void collectBatch(List<DeviceStatusMessage> batch) throws InterruptedException {
        // 阻塞等待第一条消息
        DeviceStatusMessage first = messageBuffer.take();
        batch.add(first);

        // 动态等待时间：开始等待长一点，如果有消息持续到达就缩短等待
        int waitTime = 1000; // 初始等待1秒
        int minWaitTime = 500; // 最小等待0.5秒

        while (batch.size() < batchSize) {
            DeviceStatusMessage message = messageBuffer.poll(waitTime, TimeUnit.MILLISECONDS);
            if (message == null) {
                break; // 超时退出
            }
            batch.add(message);

            // 如果有消息持续到达，缩短等待时间，加快收集速度
            if (batch.size() > 1) {
                waitTime = Math.max(minWaitTime, waitTime / 2);
            }
        }
    }


    /**
     * 发送批量消息
     */
    private void sendBatch(List<DeviceStatusMessage> batch) {
        if (batch.isEmpty()) return;

        try {
            // 限流控制
            rateLimiter.acquire(batch.size());

            // 构造批量消息
            BatchDeviceStatusMessage batchMessage = new BatchDeviceStatusMessage(batch);

            // 发送前打印推送信息
            log.info("开始批量推送设备状态消息，本次推送数量：{}", batch.size());

            // 异步发送
            rocketMQTemplate.asyncSend("device-status-update", batchMessage, new SendCallback() {
                @Override
                public void onSuccess(SendResult sendResult) {
                    log.info("批量推送成功，本次推送数量：{}，MessageId：{}", batch.size(), sendResult.getMsgId());
                }

                @Override
                public void onException(Throwable e) {
                    log.error("批量推送失败，本次推送数量：{}，错误信息：{}", batch.size(), e.getMessage());
                }
            }, 5000);

        } catch (Exception e) {
            log.error("批量推送异常，本次推送数量：{}，异常信息：{}", batch.size(), e.getMessage(), e);
        }
    }


    /**
     * 超时发送循环
     */
    private void timeoutSendLoop() {
        while (true) {
            try {
                Thread.sleep(batchTimeoutMs);

                if (!messageBuffer.isEmpty()) {
                    List<DeviceStatusMessage> timeoutBatch = new ArrayList<>();
                    messageBuffer.drainTo(timeoutBatch, batchSize);

                    if (!timeoutBatch.isEmpty()) {
                        log.info("触发超时批量推送，本次推送数量：{}", timeoutBatch.size());
                        sendBatch(timeoutBatch);
                    }
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                log.error("超时发送异常", e);
            }
        }
    }

}

