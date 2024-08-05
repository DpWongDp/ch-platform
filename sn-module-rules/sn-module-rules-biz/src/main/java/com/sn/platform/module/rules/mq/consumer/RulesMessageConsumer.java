package com.sn.platform.module.rules.mq.consumer;

import cn.hutool.core.date.LocalDateTimeUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

/**
 * <h1>规则消息消费者</h1>
 * @author laona
 * @since 2024/3/19
 */
@Slf4j
@Component
@SuppressWarnings("Duplicates")
public class RulesMessageConsumer implements Consumer<Object> {
    
    private static final String modelRuleChainId = "modelRuleChain";
    
    @Override
    public void accept(Object message) {
        log.info("[{}] - 规则消息消费者收到消息: [{}]", LocalDateTimeUtil.now(), message);
    }
}
