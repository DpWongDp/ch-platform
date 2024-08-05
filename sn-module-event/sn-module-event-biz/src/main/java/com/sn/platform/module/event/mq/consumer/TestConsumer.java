package com.sn.platform.module.event.mq.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

/**
 * 针对 {@link} 的消费者
 *
 * @author zzf
 */
@Service
@Slf4j
public class TestConsumer {

    /**
     * 函数式编辑接收消息
     */
    @Bean
    public Consumer<String> consumer() {
        return message -> {
            System.out.println("接收的sms普通消息为：" + message);
        };
    }

}
