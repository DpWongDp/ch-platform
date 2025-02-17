package com.sn.platform.module.rule.job;

import cn.hutool.core.thread.ThreadUtil;
import com.sn.platform.module.rule.enums.TaskStatusEnum;
import com.sn.platform.module.rule.events.event.SchedulingCreateEvent;
import com.sn.platform.module.rule.events.event.SchedulingDeleteEvent;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.util.StringUtils;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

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

    // 使用实例变量而不是静态变量
    @Getter
    private final ConcurrentHashMap<String, TaskWrapper> scheduledTasks;
    private final Lock taskOperationLock;

    // 任务操作的超时时间
    private static final long TASK_OPERATION_TIMEOUT = 5000L; // 5秒

    public DynamicTaskManager(ThreadPoolTaskScheduler taskScheduler) {
        this.taskScheduler = taskScheduler;
        this.scheduledTasks = new ConcurrentHashMap<>();
        this.taskOperationLock = new ReentrantLock();
    }

    /**
     * 发布定时任务创建事件
     *
     * @param event 定时任务创建事件
     */
    public void submit(SchedulingCreateEvent event) {
        log.info("submit event: {}", event);
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                eventPublisher.publishEvent(event);
            }
        });
        log.info("submit event: {}", event);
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
     * @throws TaskManagementException 任务管理异常
     */
    public void addTask(String taskId, Runnable runnable, String cronExpr) throws TaskManagementException {
        validateTaskParameters(taskId, runnable, cronExpr);

        try {
            if (taskOperationLock.tryLock(TASK_OPERATION_TIMEOUT, TimeUnit.MILLISECONDS)) {
                try {
                    // 包装原始任务，添加错误处理和监控
                    Runnable wrappedTask = wrapTask(taskId, runnable);

                    // 原子操作：移除旧任务并添加新任务
                    scheduledTasks.compute(taskId, (key, existingWrapper) -> {
                        // 如果存在旧任务，先取消
                        if (existingWrapper != null) {
                            cancelTask(existingWrapper);
                        }

                        try {
                            // 创建新任务
                            ScheduledFuture<?> future = taskScheduler.schedule(
                                    wrappedTask,
                                    new CronTrigger(cronExpr)
                            );

                            return new TaskWrapper(future, cronExpr, System.currentTimeMillis());

                        } catch (Exception e) {
                            log.error("Failed to schedule task: {}", taskId, e);
                            throw new TaskManagementException("Failed to schedule task: " + taskId, e);
                        }
                    });

                    log.info("Successfully added task: {}", taskId);

                } finally {
                    taskOperationLock.unlock();
                }
            } else {
                throw new TaskManagementException("Timeout while waiting for task operation lock");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new TaskManagementException("Interrupted while adding task: " + taskId, e);
        }
    }

    /**
     * 移除任务
     *
     * @param taskId 任务ID
     * @throws TaskManagementException 任务管理异常
     */
    public void removeTask(String taskId) throws TaskManagementException {
        if (!StringUtils.hasText(taskId)) {
            throw new IllegalArgumentException("Task ID cannot be null or empty");
        }

        try {
            if (taskOperationLock.tryLock(TASK_OPERATION_TIMEOUT, TimeUnit.MILLISECONDS)) {
                try {
                    TaskWrapper removed = scheduledTasks.remove(taskId);
                    if (removed != null) {
                        cancelTask(removed);
                        log.info("Successfully removed task: {}", taskId);
                    } else {
                        log.warn("No task found with ID: {}", taskId);
                    }
                } finally {
                    taskOperationLock.unlock();
                }
            } else {
                throw new TaskManagementException("Timeout while waiting for task operation lock");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new TaskManagementException("Interrupted while removing task: " + taskId, e);
        }
    }

    /**
     * 获取任务状态
     *
     * @param taskId 任务ID
     * @return 任务状态
     */
    public TaskStatusEnum getTaskStatus(String taskId) {
        return Optional.ofNullable(scheduledTasks.get(taskId))
                .map(wrapper -> {
                    if (wrapper.getFuture().isCancelled()) {
                        return TaskStatusEnum.CANCELLED;
                    } else if (wrapper.getFuture().isDone()) {
                        return TaskStatusEnum.COMPLETED;
                    } else {
                        return TaskStatusEnum.RUNNING;
                    }
                })
                .orElse(TaskStatusEnum.NOT_FOUND);
    }

    /**
     * 应用关闭时清理所有任务
     */
    @PreDestroy
    public void shutdown() {
        log.info("Shutting down DynamicTaskManager, cleaning up {} tasks", scheduledTasks.size());
        scheduledTasks.forEach((taskId, wrapper) -> {
            try {
                cancelTask(wrapper);
                log.info("Successfully cancelled task: {}", taskId);
            } catch (Exception e) {
                log.error("Error while cancelling task: {}", taskId, e);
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
        try {
            new CronTrigger(cronExpr);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid cron expression: " + cronExpr, e);
        }
    }

    /**
     * 包装任务，添加错误处理和监控
     */
    private Runnable wrapTask(String taskId, Runnable originalTask) {
        return () -> {
            long startTime = System.currentTimeMillis();
            try {
                log.info("Starting task execution: {}", taskId);
                originalTask.run();
                log.info("Task completed successfully: {}", taskId);
                updateTaskStatistics(taskId, System.currentTimeMillis() - startTime, true);
            } catch (Exception e) {
                log.error("Task execution failed: {}", taskId, e);
                updateTaskStatistics(taskId, System.currentTimeMillis() - startTime, false);
            }
        };
    }

    /**
     * 取消任务
     */
    private void cancelTask(TaskWrapper wrapper) {
        if (wrapper != null && wrapper.getFuture() != null) {
            boolean cancelled = wrapper.getFuture().cancel(true);
            if (!cancelled) {
                log.warn("Failed to cancel task");
                // 等待任务完成
                int attempts = 0;
                while (!wrapper.getFuture().isDone() && attempts < 3) {
                    ThreadUtil.safeSleep(100);
                    attempts++;
                }
            }
        }
    }

    /**
     * 更新任务统计信息
     */
    private void updateTaskStatistics(String taskId, long executionTime, boolean success) {
        TaskWrapper wrapper = scheduledTasks.get(taskId);
        if (wrapper != null) {
            wrapper.updateStatistics(executionTime, success);
        }
    }

    /**
     * 任务包装类
     */
    private static class TaskWrapper {
        @Getter
        private final ScheduledFuture<?> future;
        private final String cronExpression;
        private final long creationTime;
        private long lastExecutionTime;
        private long totalExecutions;
        private long failedExecutions;
        private final Lock statisticsLock = new ReentrantLock();

        public TaskWrapper(ScheduledFuture<?> future, String cronExpression, long creationTime) {
            this.future = future;
            this.cronExpression = cronExpression;
            this.creationTime = creationTime;
        }

        public void updateStatistics(long executionTime, boolean success) {
            statisticsLock.lock();
            try {
                this.lastExecutionTime = executionTime;
                this.totalExecutions++;
                if (!success) {
                    this.failedExecutions++;
                }
            } finally {
                statisticsLock.unlock();
            }
        }
    }

    /**
     * 自定义异常类
     */
    public static class TaskManagementException extends RuntimeException {
        public TaskManagementException(String message) {
            super(message);
        }

        public TaskManagementException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
