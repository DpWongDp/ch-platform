package com.sn.platform.module.rule.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.*;

import static cn.hutool.core.lang.Assert.isNull;
import static cn.hutool.core.lang.Assert.isTrue;

/**
 * @author laona
 * @since 2024-10-09
 */
@Slf4j
public class RuleApplicationTest {
    
    @Test
    void contextLoads() {
    
    }
    
    @Test
    void test_JsonUtilConvert() {
        Map map1 = BeanUtil.toBean(null, Map.class);
        isNull(map1, "入参: null");
        
        Map map2 = BeanUtil.toBean(StrUtil.EMPTY, Map.class);
        isTrue(CollectionUtil.isEmpty(map2), "入参: ''");
        
        Map map3 = BeanUtil.toBean(StrUtil.NULL, Map.class);
        isTrue(CollectionUtil.isEmpty(map3), "入参: 'null'");
        
        Map map4 = BeanUtil.toBean(new ArrayList<>(0), Map.class);
        isTrue(CollectionUtil.isEmpty(map4), "入参: 其他对象");
    }

    @ParameterizedTest
    @ValueSource(longs = {1000, 2500, 5000, 300})
    void test_util5second(Long l) {
        long start = System.currentTimeMillis();
        String res = Mono.fromCallable(() -> executeWithTimeout(() -> getResult(l), 3000L))
                .timeout(Duration.ofMillis(3_000))
                .onErrorReturn("请求超时")
                .block();
        log.info("stopwatch: [{}] ms, result: [{}]", System.currentTimeMillis() - start, res);
    }

    private String executeWithTimeout(Callable<String> task, long timeoutMillis) throws Exception {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<String> future = executor.submit(task);
        try {
            return future.get(timeoutMillis, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            future.cancel(true); // 中断任务
            throw e;
        } finally {
            executor.shutdownNow();
        }
    }

    @SneakyThrows
    private String getResult(Long bound) {
        log.info("随机数: [{}]", bound);
        Thread.sleep(bound);
        return "做大做强 -- ";
    }



    @ParameterizedTest
    @ValueSource(longs = {1000, 2500, 5000, 300})
    void test_util5second2(Long l) {
        long start = System.currentTimeMillis();

        String res = Mono.defer(() -> {
                    // 异步执行阻塞操作
                    return Mono.fromCallable(() -> getResult(l))
                            .subscribeOn(Schedulers.boundedElastic()); // 使用专用线程池执行阻塞操作
                })
                .timeout(Duration.ofMillis(3000)) // 设置超时时间
                .onErrorReturn("请求超时") // 超时处理
                .doOnError(e -> log.error("发生错误: {}", e.getMessage())) // 错误处理日志
                .block(); // 阻塞等待结果

        log.info("耗时: [{}] ms, 结果: [{}]", System.currentTimeMillis() - start, res);
    }

}
