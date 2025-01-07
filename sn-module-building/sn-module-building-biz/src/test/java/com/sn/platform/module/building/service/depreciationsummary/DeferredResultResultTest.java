package com.sn.platform.module.building.service.depreciationsummary;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.web.context.request.async.DeferredResult;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * <h1>DeferredResult 单元测试类</h1>
 *
 * @author laona
 * @since 2025/1/6
 */
@Slf4j
public class DeferredResultResultTest {

    @Test
    public void testDeferredResultSuccess() throws InterruptedException {
        DeferredResult<String> deferredResult = new DeferredResult<>();

        // 模拟异步处理
        new Thread(() -> {
            try {
                Thread.sleep(100); // 模拟耗时操作
                deferredResult.setResult("Hello, World!");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();

        // 等待结果
        Thread.sleep(200); // 等待异步线程完成
        assertEquals("Hello, World!", deferredResult.getResult());
    }


    @Test
    public void testDeferredResultTimeout() throws InterruptedException {
        DeferredResult<String> deferredResult = new DeferredResult<>(500L); // 设置超时时间为 500ms

        // 设置超时回调
        deferredResult.onTimeout(() -> deferredResult.setErrorResult("Request timeout"));

        // 模拟异步处理（不设置结果）
        new Thread(() -> {
            try {
                Thread.sleep(1000); // 模拟耗时操作（超过超时时间）
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();

        // 等待结果
        Thread.sleep(600); // 等待超时触发
        assertNull(deferredResult.getResult());
    }

    @Test
    public void testDeferredResultError() throws InterruptedException {
        DeferredResult<String> deferredResult = new DeferredResult<>();

        // 模拟异步处理
        new Thread(() -> {
            try {
                Thread.sleep(100); // 模拟耗时操作
                throw new RuntimeException("Error occurred");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (Exception e) {
                deferredResult.setErrorResult(e.getMessage()); // 设置错误结果
            }
        }).start();

        // 等待结果
        Thread.sleep(200); // 等待异步线程完成
        String result = (String) deferredResult.getResult();
        assertEquals("Error occurred", result);
    }

    @Test
    public void testDeferredResultCompletionCallback() throws InterruptedException {
        DeferredResult<String> deferredResult = new DeferredResult<>();
        AtomicBoolean isCompleted = new AtomicBoolean(false);

        // 设置完成回调
        deferredResult.onCompletion(() -> {
            isCompleted.set(true); // 标记完成
        });

        // 模拟异步处理
        new Thread(() -> {
            try {
                Thread.sleep(100); // 模拟耗时操作
                deferredResult.setResult("Hello, World!"); // 设置结果
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();

        // 等待异步操作完成
        Thread.sleep(200); // 确保异步线程有足够时间执行

        // 验证完成回调是否触发
        assertTrue(isCompleted.get(), "Completion callback should be triggered");
    }

    @Test
    public void testDeferredResultConcurrency() throws InterruptedException {
        int numThreads = 10;
        ExecutorService executorService = Executors.newFixedThreadPool(numThreads);
        CountDownLatch latch = new CountDownLatch(numThreads);
        AtomicInteger successCount = new AtomicInteger(0);

        for (int i = 0; i < numThreads; i++) {
            executorService.submit(() -> {
                DeferredResult<String> deferredResult = new DeferredResult<>();

                // 模拟异步处理
                new Thread(() -> {
                    try {
                        Thread.sleep(100); // 模拟耗时操作
                        deferredResult.setResult("Hello, World!");
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }).start();

                // 等待结果
                try {
                    Thread.sleep(200); // 等待异步线程完成
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                String result = (String) deferredResult.getResult();
                if ("Hello, World!".equals(result)) {
                    successCount.incrementAndGet();
                }
                latch.countDown();
            });
        }

        latch.await(); // 等待所有线程完成
        assertEquals(numThreads, successCount.get()); // 验证所有请求是否成功
        executorService.shutdown();
    }

    @Test
    public void testDeferredResultCancel() throws InterruptedException {
        DeferredResult<String> deferredResult = new DeferredResult<>();

        // 模拟异步处理
        new Thread(() -> {
            try {
                Thread.sleep(100); // 模拟耗时操作
                deferredResult.setResult("Hello, World!");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();

        // 取消 DeferredResult
        deferredResult.setResult(null);

        // 验证结果
        Thread.sleep(200); // 等待异步线程完成
        assertNull(deferredResult.getResult());
    }
}
