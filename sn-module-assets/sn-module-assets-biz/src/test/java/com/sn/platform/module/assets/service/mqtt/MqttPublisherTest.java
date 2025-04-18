package com.sn.platform.module.assets.service.mqtt;

import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.*;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import reactor.core.Disposable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import reactor.util.function.Tuples;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

@Slf4j
// @SpringBootTest
// @ComponentScan(
//         excludeFilters = @ComponentScan.Filter(
//                 type = FilterType.REGEX,
//                 pattern = "com\\.sn\\.platform\\.module\\.assets\\.mqtt\\.consumer\\.realtime\\..*"
//         )
// )
public class MqttPublisherTest {

    private static final String MQTT_URL = "tcp://192.168.1.211:1883";
    private static final String MQTT_USERNAME = "senergy";
    private static final String MQTT_PASSWORD = "senergy.123!";
    private static final String MQTT_CLIENT_ID = "sn-client-assets-" + UUID.randomUUID().toString();
    private static final String MQTT_TOPIC = "/iot/real_time_data/properties";

    private MqttClient mqttClient;
    private ObjectMapper objectMapper = new ObjectMapper();

    private static final int QOS = 1;
    private static final int BATCH_SIZE = 1_000_000_000; // 批量消息数
    private static final int THREAD_POOL_SIZE = 6; // 并行线程数


    @BeforeEach
    public void setup() throws MqttException {
        // 使用内存持久化
        MemoryPersistence persistence = new MemoryPersistence();

        // 创建MQTT客户端
        mqttClient = new MqttClient(MQTT_URL, MQTT_CLIENT_ID, persistence);

        // 配置MQTT连接选项
        MqttConnectOptions connectOptions = new MqttConnectOptions();
        connectOptions.setUserName(MQTT_USERNAME);
        connectOptions.setPassword(MQTT_PASSWORD.toCharArray());
        connectOptions.setCleanSession(true);
        connectOptions.setAutomaticReconnect(true);
        connectOptions.setConnectionTimeout(10);

        // 连接到MQTT服务器
        mqttClient.connect(connectOptions);

        System.out.println("Connected to MQTT broker: " + MQTT_URL);
    }

    @AfterEach
    public void tearDown() throws MqttException {
        if (mqttClient != null && mqttClient.isConnected()) {
            mqttClient.disconnect();
            mqttClient.close();
            System.out.println("Disconnected from MQTT broker");
        }
    }

    @Test
    public void testReactiveMqttMessagePublishing() throws Exception {
        // 创建消息模板
        Map<String, Object> messageTemplate = new HashMap<>();
        messageTemplate.put("meterType", "electric");
        messageTemplate.put("thingId", "FJ_18D_B1_DYJK_D1AT961_91_1_53");

        Map<String, Object> payload = new HashMap<>();
        payload.put("fault_status", 0);
        messageTemplate.put("payload", payload);

        // 将消息转换为可重用的JSON字符串
        final String messageContent = objectMapper.writeValueAsString(messageTemplate);
        final byte[] payloadBytes = messageContent.getBytes(StandardCharsets.UTF_8);
        final int qos = 2; // 至少一次

        // 配置参数
        final int totalMessages = 100_000_000;
        final int concurrency = 2; // 并发数
        final int batchSize = 1000; // 每批处理的消息数

        // 创建性能监控
        final AtomicInteger successCounter = new AtomicInteger(0);
        final AtomicInteger failureCounter = new AtomicInteger(0);
        final long startTime = System.currentTimeMillis();

        // 创建MQTT消息工厂方法
        Function<Integer, MqttMessage> createMqttMessage = index -> {
            MqttMessage mqttMessage = new MqttMessage(payloadBytes);
            mqttMessage.setQos(qos);
            return mqttMessage;
        };

        // 定义MQTT发布函数
        Function<MqttMessage, Mono<Void>> publishMessage = message -> {
            return Mono.fromCallable(() -> {
                        try {
                            mqttClient.publish(MQTT_TOPIC, message);
                            successCounter.incrementAndGet();

                            // 每10000条消息打印一次进度
                            int count = successCounter.get();
                            if (count % 10000 == 0) {
                                long elapsed = System.currentTimeMillis() - startTime;
                                double rate = count * 1000.0 / elapsed;
                                log.info("Progress: {} messages sent, Rate: {}/sec", count, String.format("%.2f", rate));
                            }
                            return null;
                        } catch (Exception e) {
                            failureCounter.incrementAndGet();
                            log.error("Failed to publish message", e);
                            throw e;
                        }
                    })
                    .onErrorResume(e -> {
                        // 出错时也继续处理
                        return Mono.empty();
                    })
                    .subscribeOn(Schedulers.boundedElastic()).then();  // 使用弹性线程池
        };

        // 创建定期报告器
        Disposable reporter = Flux.interval(Duration.ofSeconds(5))
                .takeUntilOther(Mono.delay(Duration.ofHours(2)))  // 最多运行2小时
                .subscribe(tick -> {
                    int success = successCounter.get();
                    int failures = failureCounter.get();
                    long elapsed = System.currentTimeMillis() - startTime;
                    double rate = success * 1000.0 / elapsed;
                    double percentage = (success + failures) * 100.0 / totalMessages;

                    log.info("Status: {}/{} messages ({}%), Rate: {}/sec, Failed: {}",
                            success, totalMessages,
                            String.format("%.2f", percentage),
                            String.format("%.2f", rate),
                            failures);
                });

        // 使用Flux创建并发布消息
        Flux.range(0, totalMessages)
                .buffer(batchSize)  // 将消息分批处理
                .flatMap(batch -> {
                    return Flux.fromIterable(batch)
                            .map(createMqttMessage)
                            .flatMap(publishMessage, concurrency);  // 控制并发数
                }, concurrency)
                .timeout(Duration.ofHours(2))  // 设置超时
                .doOnComplete(() -> {
                    long totalTime = System.currentTimeMillis() - startTime;
                    log.info("MQTT Publishing completed: {} messages sent in {} ms",
                            successCounter.get(), totalTime);
                    log.info("Success rate: {}%, Average rate: {} msgs/sec",
                            String.format("%.2f", successCounter.get() * 100.0 / totalMessages),
                            String.format("%.2f", successCounter.get() * 1000.0 / totalTime));
                })
                .doFinally(signal -> {
                    reporter.dispose();  // 停止报告器
                })
                .blockLast();  // 等待所有消息发送完成
    }

    @Test
    public void testMultiThreadedMqttMessagePublishing() throws Exception {
        // 创建消息模板
        Map<String, Object> messageTemplate = new HashMap<>();
        messageTemplate.put("meterType", "electric");
        messageTemplate.put("thingId", "FJ_18D_B1_DYJK_D1AT961_91_1_53");

        Map<String, Object> payload = new HashMap<>();
        payload.put("fault_status", 0);
        messageTemplate.put("payload", payload);

        // 将消息转换为可重用的JSON字符串
        final String messageContent = objectMapper.writeValueAsString(messageTemplate);
        final byte[] payloadBytes = messageContent.getBytes(StandardCharsets.UTF_8);
        final int qos = 1; // 至少一次

        // 配置参数
        final int totalMessages = 100_000_000;
        final int threadCount = 2; // 并发线程数
        final int batchSize = 100; // 每个线程每批处理的消息数
        final int logFrequency = 10000; // 日志记录频率

        // 创建线程安全的计数器
        final AtomicInteger messageCounter = new AtomicInteger(0);
        final AtomicInteger successCounter = new AtomicInteger(0);
        final AtomicInteger failureCounter = new AtomicInteger(0);

        // 创建线程池
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        // 创建CountDownLatch来等待所有任务完成
        CountDownLatch latch = new CountDownLatch(totalMessages);

        // 创建性能监控
        final long startTime = System.currentTimeMillis();

        // 定期输出进度的任务
        ScheduledExecutorService monitorExecutor = Executors.newSingleThreadScheduledExecutor();
        monitorExecutor.scheduleAtFixedRate(() -> {
            int processed = messageCounter.get();
            if (processed > 0) {
                long elapsed = System.currentTimeMillis() - startTime;
                double messagesPerSecond = processed * 1000.0 / elapsed;
                log.info("Progress: {}/{} messages sent ({}%), Rate: {}/sec, Success: {}, Failed: {}",
                        processed, totalMessages,
                        String.format("%.2f", processed * 100.0 / totalMessages),
                        String.format("%.2f", messagesPerSecond),
                        successCounter.get(),
                        failureCounter.get());
            }
        }, 5, 5, TimeUnit.SECONDS);

        // 提交任务到线程池
        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                try {
                    // 预创建可重用的MQTT消息对象
                    MqttMessage mqttMessage = new MqttMessage(payloadBytes);
                    mqttMessage.setQos(qos);

                    while (messageCounter.get() < totalMessages) {
                        // 获取此线程要处理的下一批消息
                        int startIndex = messageCounter.getAndAdd(batchSize);
                        if (startIndex >= totalMessages) {
                            break; // 已经达到总数，退出循环
                        }

                        // 计算实际要处理的消息数（处理边界情况）
                        int actualBatch = Math.min(batchSize, totalMessages - startIndex);

                        // 处理这批消息
                        for (int j = 0; j < actualBatch; j++) {
                            try {
                                // 发布消息到MQTT代理
                                mqttClient.publish(MQTT_TOPIC, mqttMessage);
                                successCounter.incrementAndGet();
                            } catch (Exception e) {
                                failureCounter.incrementAndGet();
                                log.error("Failed to publish message at index {}", startIndex + j, e);
                            } finally {
                                latch.countDown();
                            }
                        }

                        // 适当让出CPU资源，避免单个线程过度占用
                        if (actualBatch == batchSize) {
                            Thread.yield();
                        }
                    }
                } catch (Exception e) {
                    log.error("Thread execution failed", e);
                }
            });
        }

        // 等待所有消息发送完成
        try {
            boolean completed = latch.await(2, TimeUnit.HOURS);
            if (!completed) {
                log.warn("Timed out waiting for all messages to be sent");
            }
        } catch (InterruptedException e) {
            log.warn("Interrupted while waiting for completion", e);
            Thread.currentThread().interrupt();
        }

        // 停止监控任务
        monitorExecutor.shutdown();

        // 关闭线程池
        executor.shutdown();
        try {
            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        // 打印最终结果
        long totalTime = System.currentTimeMillis() - startTime;
        log.info("MQTT Publishing completed: {} messages sent in {} ms",
                successCounter.get(), totalTime);
        log.info("Success rate: {}%, Average rate: {} msgs/sec",
                String.format("%.2f", successCounter.get() * 100.0 / totalMessages),
                String.format("%.2f", successCounter.get() * 1000.0 / totalTime));
    }



    // @Disabled
    @Test
    public void testContinuousMqttMessagePublishing() throws Exception {
        // 创建消息内容
        Map<String, Object> message = new HashMap<>();
        message.put("meterType", "electric");
        message.put("thingId", "FJ_18D_B1_DYJK_D1AT961_91_1_53");

        Map<String, Object> payload = new HashMap<>();
        payload.put("fault_status", 0);
        message.put("payload", payload);

        // 将消息转换为JSON字符串
        String messageContent = objectMapper.writeValueAsString(message);
        byte[] payloads = messageContent.getBytes();

        // 设置消息质量
        int qos = 1; // 至少一次

        // 连续发送消息
        int messageCount = 0;
        //
        // Flux.range(0, 100_000_000)
        //         .map(n -> Tuples.of(n, new MqttMessage(messageContent.getBytes())))
        //         .flatMap(tp2 -> mqttClient.publish(MQTT_TOPIC, tp2.getT2()))
        //         .onErrorResume(e -> {
        //
        //         })


        try {
            while (true) {
                MqttMessage mqttMessage = new MqttMessage(messageContent.getBytes());
                mqttMessage.setQos(qos);

                mqttClient.publish(MQTT_TOPIC, mqttMessage);
                messageCount++;

                // System.out.println("Published message #" + messageCount + ": " + messageContent);

                // 每秒发送一条消息
                TimeUnit.NANOSECONDS.sleep(1);

                // 可选：设置一个终止条件，例如发送100条消息后停止
                // 如果需要一直发送，可以注释掉这个条件
                if (messageCount >= 100000000) {
                    break;
                }
                if (messageCount % 1000 == 0) {
                    log.info("Published message #" + messageCount/* + ": " + messageContent*/);
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Message publishing interrupted");
        }
    }
}
