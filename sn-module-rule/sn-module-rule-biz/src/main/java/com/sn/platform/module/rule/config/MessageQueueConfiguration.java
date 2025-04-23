package com.sn.platform.module.rule.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author laona
 * @since 2025/4/23
 */
@Configuration
public class MessageQueueConfiguration {

    /**
     * 为消息处理创建专用线程池（告警规则）
     */
    @Bean("messageProcessorPool")
    public Executor messageProcessorExecutor() {
        return new ThreadPoolExecutor(
                8,                           // 核心线程数
                16,                          // 最大线程数
                60, TimeUnit.SECONDS,        // 空闲线程存活时间
                new LinkedBlockingQueue<>(1000),  // 工作队列
                new ThreadFactory() {
                    private final AtomicInteger counter = new AtomicInteger(1);

                    @Override
                    public Thread newThread(Runnable r) {
                        return new Thread(r, "RuleMsgProcessor-" + counter.getAndIncrement());
                    }
                },
                new ThreadPoolExecutor.CallerRunsPolicy()  // 拒绝策略
        );
    }


    /**
     * 为消息处理创建专用线程池（场景联动）
     */
    @Bean("messageSceneProcessorExecutor")
    public Executor messageSceneProcessorExecutor() {
        return new ThreadPoolExecutor(
                8,                           // 核心线程数
                16,                          // 最大线程数
                60, TimeUnit.SECONDS,        // 空闲线程存活时间
                new LinkedBlockingQueue<>(1000),  // 工作队列
                new ThreadFactory() {
                    private final AtomicInteger counter = new AtomicInteger(1);

                    @Override
                    public Thread newThread(Runnable r) {
                        return new Thread(r, "SceneMsgProcessor-" + counter.getAndIncrement());
                    }
                },
                new ThreadPoolExecutor.CallerRunsPolicy()  // 拒绝策略
        );
    }
}
