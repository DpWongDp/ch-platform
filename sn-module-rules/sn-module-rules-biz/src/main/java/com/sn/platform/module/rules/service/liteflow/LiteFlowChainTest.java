package com.sn.platform.module.rules.service.liteflow;

import com.yomahub.liteflow.core.FlowExecutor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.annotation.Resource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * <h1>规则引擎测试类</h1>
 * @author laona
 * @since 2024-07-23
 */
@TestMethodOrder(MethodOrderer.class)
@Slf4j
@SpringBootTest
public class LiteFlowChainTest {
    
    private static final String DEVICE_RULE_CHAIN = "deviceRuleChain";
    
    @Resource
    private FlowExecutor flowExecutor;
    @Resource
    private RocketMQTemplate rocketMQTemplate;
    
    @Test
    void contentLoad() {
        log.info("lite flow chain test starting...");
    }
    
    @Order(1)
    @Test
    void test_deviceRuleChain_success() {
        assertNotNull(flowExecutor.execute2Resp(DEVICE_RULE_CHAIN));
        assertTrue(flowExecutor.execute2Resp(DEVICE_RULE_CHAIN).isSuccess());
        assertEquals(6,
                flowExecutor.execute2Resp(DEVICE_RULE_CHAIN)
                        .getSlot()
                        .getExecuteSteps()
                        .size()
        );
    }
    
    @Order(2)
    @Test
    void test_deviceRuleChain_getOneMessageFromMQ_success() {
    
    }
}
