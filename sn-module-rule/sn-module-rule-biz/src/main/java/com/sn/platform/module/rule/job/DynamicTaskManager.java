package com.sn.platform.module.rule.job;

import cn.hutool.core.thread.ThreadUtil;
import com.sn.platform.module.rule.events.event.SchedulingCreateEvent;
import com.sn.platform.module.rule.events.event.SchedulingDeleteEvent;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.util.StringUtils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

/**
 * @author laona
 * @since 2025/2/11
 */
@Slf4j
@Component
public class DynamicTaskManager {

    @Resource
    private ThreadPoolTaskScheduler taskScheduler;
    @Resource
    private ApplicationEventPublisher eventPublisher;

    private final Map<String, ScheduledFuture<?>> scheduledTasks;

    public DynamicTaskManager(ThreadPoolTaskScheduler taskScheduler) {
        this.taskScheduler = taskScheduler;
        this.scheduledTasks = new ConcurrentHashMap<>();
    }

    /**
     * 发布定时任务创建事件
     *
     * @param event 定时任务创建事件
     */
    public void submit(SchedulingCreateEvent event) {
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                eventPublisher.publishEvent(event);
            }
        });
    }

    /**
     * 发布定时任务删除事件
     *
     * @param event 定时任务删除事件
     */
    public void submit(SchedulingDeleteEvent event) {
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                eventPublisher.publishEvent(event);
            }
        });
    }

    /**
     * 添加任务
     *
     * @param taskId   任务ID
     * @param runnable 任务实现
     * @param cronExpr cron表达式
     */
    public void addTask(String taskId, Runnable runnable, String cronExpr) {
        validateTaskParameters(taskId, runnable, cronExpr);

        Runnable wrappedTask = () -> {
            try {
                log.info("[DynamicTaskManager] Starting task execution: {}", taskId);
                runnable.run();
                log.info("[DynamicTaskManager] Task completed: {}", taskId);
            } catch (Exception e) {
                log.error("[DynamicTaskManager] Task execution failed: {}", taskId, e);
            }
        };

        scheduledTasks.compute(taskId, (key, existingFuture) -> {
            if (existingFuture != null) {
                cancelTask(existingFuture);
            }
            return taskScheduler.schedule(wrappedTask, new CronTrigger(cronExpr));
        });
    }

    /**
     * 移除任务
     *
     * @param taskId 任务ID
     */
    public void removeTask(String taskId) {
        if (!StringUtils.hasText(taskId)) {
            throw new IllegalArgumentException("Task ID cannot be null or empty");
        }
        ScheduledFuture<?> removed = scheduledTasks.remove(taskId);
        if (removed != null) {
            cancelTask(removed);
            log.info("[DynamicTaskManager] Removed task: {}", taskId);
        }
    }

    @PreDestroy
    public void shutdown() {
        log.info("[DynamicTaskManager] Shutting down task manager");
        scheduledTasks.forEach((taskId, future) -> {
            try {
                cancelTask(future);
                log.info("[DynamicTaskManager] Cancelled task: {}", taskId);
            } catch (Exception e) {
                log.error("[DynamicTaskManager] Error cancelling task: {}", taskId, e);
            }
        });
        scheduledTasks.clear();
    }

    /**
     * 验证任务参数
     */
    private void validateTaskParameters(String taskId, Runnable runnable, String cronExpr) {
        if (!StringUtils.hasText(taskId)) {
            throw new IllegalArgumentException("Task ID cannot be null or empty");
        }
        if (runnable == null) {
            throw new IllegalArgumentException("Task runnable cannot be null");
        }
        if (!StringUtils.hasText(cronExpr)) {
            throw new IllegalArgumentException("Cron expression cannot be null or empty");
        }
        new CronTrigger(cronExpr); // Validate cron expression
    }

    /**
     * 取消任务
     */
    private void cancelTask(ScheduledFuture<?> future) {
        if (future != null) {
            if (!future.cancel(true)) {
                log.warn("[DynamicTaskManager] Failed to cancel task");
                int attempts = 0;
                while (!future.isDone() && attempts < 3) {
                    ThreadUtil.safeSleep(100);
                    attempts++;
                }
            }
        }
    }
}
