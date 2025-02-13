package com.sn.platform.module.rule.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;

/**
 * <h1> cron 任务配置 </h1>
 *
 * @author laona
 * @since 2025/2/11
 */
@Configuration
public class SchedulingConfiguration implements SchedulingConfigurer {

    @Value("${scheduling.pool-size:10}")
    private int poolSize;

    @Bean
    public ThreadPoolTaskScheduler taskScheduler() {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();

        // 设置线程池大小
        scheduler.setPoolSize(poolSize);
        // 设置线程名前缀
        scheduler.setThreadNamePrefix("RULE-TASK-POOL-");
        // 等待所有任务完成再关闭线程池
        scheduler.setWaitForTasksToCompleteOnShutdown(true);
        // 设置等待时间
        scheduler.setAwaitTerminationSeconds(60);
        // 初始化
        scheduler.initialize();

        return scheduler;
    }

    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        taskRegistrar.setTaskScheduler(taskScheduler());
    }
}
