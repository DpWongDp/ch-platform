package com.sn.platform.module.assets.framework.core.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 因为目前当前服务使用了事件驱动，配置一个线程池进行异步使用
 * 后续如果其他服务也需要，需要将这个线程池提到framework模块，公共支持
 *
 * @author LLD
 * @date 2024/7/17
 */
@Slf4j
@Configuration
@EnableAsync
public class AsyncConfiguration {

    @Bean("deviceMessageExecutor")
    public Executor deviceMessageExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 动态获取服务器 CPU 核心数
        int cpuCores = Runtime.getRuntime().availableProcessors();
        int corePoolSize = Math.max(2, cpuCores / 2);  // 最低2核，不超过实际核心数的一半
        int maxPoolSize = corePoolSize * 2;           // 最大线程数设为 CPU 核心数的2倍

        // 动态计算队列容量（基于内存的 1/100）
        long maxMemory = Runtime.getRuntime().maxMemory();
        int queueCapacity = (int) (maxMemory / (1024 * 1024)) / 100;  // 转换为MB后取1/100

        executor.setCorePoolSize(corePoolSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(Math.max(100, queueCapacity));  // 最小队列容量100
        executor.setKeepAliveSeconds(60);
        executor.setThreadNamePrefix("deviceMessageExecutor-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        // 初始化前执行自定义校验
        validateConfiguration(executor);
        executor.initialize();
        return executor;
    }

    @Bean(name = "elasticsearchTaskExecutor")
    public Executor elasticsearchTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 动态获取服务器 CPU 核心数
        int cpuCores = Runtime.getRuntime().availableProcessors();
        int corePoolSize = Math.max(2, cpuCores / 2);  // 最低2核，不超过实际核心数的一半
        int maxPoolSize = corePoolSize * 2;           // 最大线程数设为 CPU 核心数的2倍

        // 动态计算队列容量（基于内存的 1/100）
        long maxMemory = Runtime.getRuntime().maxMemory();
        int queueCapacity = (int) (maxMemory / (1024 * 1024)) / 100;  // 转换为MB后取1/100

        executor.setCorePoolSize(corePoolSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(Math.max(100, queueCapacity));  // 最小队列容量100
        executor.setKeepAliveSeconds(60);
        executor.setThreadNamePrefix("elasticsearchTaskExecutor-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        // 初始化前执行自定义校验
        validateConfiguration(executor);
        executor.initialize();
        return executor;
    }


    @Bean(name = "commonTaskExecutor")
    public Executor commonTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 动态获取服务器 CPU 核心数
        int cpuCores = Runtime.getRuntime().availableProcessors();
        int corePoolSize = Math.max(2, cpuCores / 2);  // 最低2核，不超过实际核心数的一半
        int maxPoolSize = corePoolSize * 2;           // 最大线程数设为 CPU 核心数的2倍

        // 动态计算队列容量（基于内存的 1/100）
        long maxMemory = Runtime.getRuntime().maxMemory();
        int queueCapacity = (int) (maxMemory / (1024 * 1024)) / 100;  // 转换为MB后取1/100

        executor.setCorePoolSize(corePoolSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(Math.max(100, queueCapacity));  // 最小队列容量100
        executor.setKeepAliveSeconds(60);
        executor.setThreadNamePrefix("commonTaskExecutor-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        // 初始化前执行自定义校验
        validateConfiguration(executor);
        executor.initialize();
        return executor;
    }

    // 配置校验逻辑
    private void validateConfiguration(ThreadPoolTaskExecutor executor) {
        if (executor.getCorePoolSize() < 2) {
            log.warn("检测到异常核心线程数配置，已重置为最小值2");
            executor.setCorePoolSize(2);
        }
        if (executor.getQueueCapacity() < 100) {
            log.warn("队列容量过小，已重置为100");
            executor.setQueueCapacity(100);
        }
    }

}
