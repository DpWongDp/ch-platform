package com.sn.platform.module.security.service.alarmrecord;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.websocket.core.sender.WebSocketMessageSender;
import com.sn.platform.module.security.websocket.message.AlarmRecordMessage;
import groovy.util.logging.Slf4j;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

/**
 * @author laona
 * @since 2025/5/26
 */
@Slf4j
@SpringBootTest
@ComponentScan(
        basePackages = "com.sn.platform",
        excludeFilters = @ComponentScan.Filter(
                pattern = "com.sn.platform.module.security.websocket.*"
        )
)
public class AlarmRecordServiceImplTest {

    @Autowired
    private WebSocketMessageSender webSocketMessageSender;

    @Test
    void test_websocket_anonymous() {
        // 当前消息经过内部 listener 处理器进行处理，可以确保消息广播📢
        AlarmRecordMessage message1 = new AlarmRecordMessage();
        message1.setAlarmName("告警记录---消息1");
        webSocketMessageSender.sendObject("ch_alarm-record-message-receive", JSONUtil.toJsonStr(message1));

        // 直接发送，不收应用内部管理
        AlarmRecordMessage message2 = new AlarmRecordMessage();
        message2.setAlarmName("告警记录---消息2");
        webSocketMessageSender.sendObject("alarm-record-to-bim", JSONUtil.toJsonStr(message2));
    }

    /**
     * 测试 websocket 发送
     */
    @Test
    void test_websocket_broadcast() {

        Flux.interval(Duration.ofSeconds(1))
                .flatMap(this::convertMessage)
                .flatMap(msg -> {
                    webSocketMessageSender.sendObject(UserTypeEnum.ADMIN.getValue(), "test_websocket_broadcast", JSONUtil.toJsonStr(msg));
                    return Mono.just(msg);
                })
                .take(100)
                .onErrorStop()
                .log()
                .blockLast();
    }

    private Mono<TextMessage> convertMessage(Long num) {
        return Mono.just(TextMessage.of(num, "test_websocket_broadcast message"));
    }

    @Data
    @AllArgsConstructor(staticName = "of")
    @NoArgsConstructor
    static
    class TextMessage {
        Long number;
        String text;
    }
}
