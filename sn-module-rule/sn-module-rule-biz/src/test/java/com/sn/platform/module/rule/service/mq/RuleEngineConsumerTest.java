package com.sn.platform.module.rule.service.mq;

import cn.hutool.core.lang.Assert;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.stream.binding.BindingService;

/**
 * <h1>规则消息消费者</h1>
 * @author laona
 * @since 2024-10-23
 */
@Slf4j
@SpringBootTest
// @ComponentScan(excludeFilters = {
//         @ComponentScan.Filter(classes = RealTimeMessageConsumer.class),
// })
// @EnableAutoConfiguration(exclude = {RealTimeMessageConsumer.class})
public class RuleEngineConsumerTest {
    
    // @TestConfiguration
    // static class TestConfig {
    //
    //     @Bean
    //     public RealTimeMessageConsumer realTimeMessageConsumer() {
    //         return null;  // 设置为 null，避免注入
    //     }
    // }
    
    
    @Autowired
    private BindingService bindingService;
    
    @Test
    void test_bindServiceCheck() {
        String[] consumerBindingNames = bindingService.getConsumerBindingNames();
        Assert.notEmpty(consumerBindingNames, "consumerBindings is empty");
        log.info("consumerBindingNames: [{}]", consumerBindingNames);
        // Assert.isTrue(consumerBindings.stream().filter(b -> b.getBindingName().equals("")).findAny(), "consumerBindings is empty");
    }
    
}
