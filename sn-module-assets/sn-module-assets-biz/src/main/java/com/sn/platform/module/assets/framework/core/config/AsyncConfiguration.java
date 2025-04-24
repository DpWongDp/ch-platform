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
        int corePoolSize = cpuCores * 2;
        int maxPoolSize = cpuCores * 4;

        // 动态计算队列容量（基于内存的 1/100）
        long maxMemory = Runtime.getRuntime().maxMemory() / (1024 * 1024);
        int queueCapacity = Math.min((int) (maxMemory / 100), 10000);

        executor.setCorePoolSize(corePoolSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(queueCapacity);
        executor.setKeepAliveSeconds(60);
        executor.setThreadNamePrefix("deviceMessageExecutor-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());

        // 强制预热核心线程
        executor.setAllowCoreThreadTimeOut(false);
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(60);

        executor.initialize();
        return executor;
    }

    @Bean(name = "elasticsearchTaskExecutor")
    public Executor elasticsearchTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 动态获取服务器 CPU 核心数
        int cpuCores = Runtime.getRuntime().availableProcessors();
        int corePoolSize = cpuCores * 2;
        int maxPoolSize = cpuCores * 4;

        // 动态计算队列容量（基于内存的 1/100）
        long maxMemory = Runtime.getRuntime().maxMemory() / (1024 * 1024);
        int queueCapacity = Math.min((int) (maxMemory / 100), 10000);

        executor.setCorePoolSize(corePoolSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(queueCapacity);
        executor.setKeepAliveSeconds(60);
        executor.setThreadNamePrefix("elasticsearchTaskExecutor-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());

        // 强制预热核心线程
        executor.setAllowCoreThreadTimeOut(false);
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(60);

        executor.initialize();
        return executor;
    }


//    @Bean(name = "commonTaskExecutor")
//    public Executor commonTaskExecutor() {
//        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
//
//        // 动态获取服务器 CPU 核心数
//        int cpuCores = Runtime.getRuntime().availableProcessors();
//        int corePoolSize = cpuCores * 2;
//        int maxPoolSize = cpuCores * 4;
//
//        // 动态计算队列容量（基于内存的 1/100）
//        long maxMemory = Runtime.getRuntime().maxMemory() / (1024 * 1024);
//        int queueCapacity = Math.min((int) (maxMemory / 100), 10000);
//
//        executor.setCorePoolSize(corePoolSize);
//        executor.setMaxPoolSize(maxPoolSize);
//        executor.setQueueCapacity(queueCapacity);
//        executor.setKeepAliveSeconds(60);
//        executor.setThreadNamePrefix("commonTaskExecutor-");
//        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());
//
//        // 初始化前执行自定义校验
//        validateConfiguration(executor);
//        executor.initialize();
//        return executor;
//    }


}
