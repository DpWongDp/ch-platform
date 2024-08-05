package com.sn.platform.module.risk.juc;

import cn.hutool.core.thread.ThreadUtil;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.concurrent.Semaphore;
import java.util.stream.Stream;

/**
 * <h1>Semaphore</h1>
 * @author laona
 * @since 2024-07-08
 */
@Slf4j
public class SemaphoreTest {
    
    private static final Semaphore semaphore = new Semaphore(5);
    
    @SneakyThrows
    @ParameterizedTest
    @MethodSource({"times"})
    void test_semaphore(Integer times) {
        for (int i = 0; i < times; i++) {
            ThreadUtil.newThread(() -> {
                try {
                    semaphore.acquire();
                    log.info("[{}] 当前线程: [{}], 还剩信号量: [{}]", times, Thread.currentThread().getName(), semaphore.availablePermits());
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    log.error("[{}] - [{}] 发生错误: [{}]", times, Thread.currentThread().getName(), e.getLocalizedMessage());
                } finally {
                    semaphore.release();
                }
            }, "线程-" + i).start();
        }
        Thread.sleep(5000);
    }
    
    private static Stream<Integer> times() {
        return Stream.of(1, 5, 10);
    }
}
