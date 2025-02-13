package com.sn.platform.module.rule;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.thread.ThreadUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.Trigger;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

/**
 * <h1>定时任务管理类</h1>
 *
 * @author laona
 * @since 2025/2/10
 */
@Slf4j
public class CronTaskManagerTest {

    private final TaskScheduler taskScheduler;
    private final Map<String, ScheduledFuture<?>> taskMap = new ConcurrentHashMap<>();

    public CronTaskManagerTest() {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        scheduler.setPoolSize(10);
        scheduler.initialize();
        this.taskScheduler = scheduler;
    }

    @Test
    void test_taskManager() {
        String cronExpr1 = "0/5 * * * * ?";
        addTask("task-001", () -> {
            log.info("task-001: 任务执行中，{}, 时间: {}", cronExpr1, LocalDateTimeUtil.now());
        }, cronExpr1);

        String cronExpr2 = "0/3 * * * * ?";
        addTask("task-002", () -> {
            log.info("task-002: 任务执行中，{}, 时间: {}", cronExpr2, LocalDateTimeUtil.now());
        }, cronExpr2);

        new Thread(() -> {
            ThreadUtil.safeSleep(8000);
            removeTask("task-002");
        }).start();

        ThreadUtil.safeSleep(20_000L);
    }


    /**
     * 添加任务
     *
     * @param taskId   任务唯一标识
     * @param task     任务逻辑（Runnable）
     * @param cronExpr Cron 表达式
     */
    public void addTask(String taskId, Runnable task, String cronExpr) {
        if (taskMap.containsKey(taskId)) {
            log.warn("任务已存在: {}", taskId);
            return;
        }

        Trigger trigger = new CronTrigger(cronExpr);
        ScheduledFuture<?> scheduledFuture = taskScheduler.schedule(task, trigger);
        taskMap.put(taskId, scheduledFuture);
        log.info("任务已添加: {}, Cron 表达式: {}", taskId, cronExpr);
    }


    /**
     * 移除任务
     *
     * @param taskId 任务唯一标识
     */
    public void removeTask(String taskId) {
        ScheduledFuture<?> scheduledFuture = taskMap.get(taskId);
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true); // 取消任务
            taskMap.remove(taskId);
            log.info("任务已移除: {}", taskId);
        } else {
            log.info("任务不存在: {}", taskId);
        }
    }


    /**
     * 检查任务是否存在
     *
     * @param taskId 任务唯一标识
     * @return 是否存在
     */
    public boolean hasTask(String taskId) {
        return taskMap.containsKey(taskId);
    }
}
