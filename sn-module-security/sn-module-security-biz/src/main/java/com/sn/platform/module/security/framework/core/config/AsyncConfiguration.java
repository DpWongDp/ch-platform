package com.sn.platform.module.security.framework.core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 因为目前当前服务使用了事件驱动，配置一个线程池进行异步使用
 * 后续如果其他服务也需要，需要将这个线程池提到framework模块，公共支持
 * @author LLD
 * @date 2024/7/17
 */
@Configuration
@EnableAsync
public class AsyncConfiguration {

    @Bean(name = "taskExecutor")
    public Executor taskExecutor(){
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // FIXME: 目前暂时使用该配置，可根据实际服务器情况调整
        // 核心线程数
        executor.setCorePoolSize(5);
        // 最大线程数
        executor.setMaxPoolSize(20);
        // 队列容量
        executor.setQueueCapacity(2000);
        // 空闲线程存活事件
        executor.setKeepAliveSeconds(60);
        // 线程名称前缀，用于调试排查
        executor.setThreadNamePrefix("Async-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        executor.initialize();
        return executor;
    }
}
