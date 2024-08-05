package com.sn.platform.module.risk.condition;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author laona
 * @since 2024/1/18
 */
@SpringBootTest
public class ConditionAnnotationTest {
    
    @Autowired
    private NetworkService networkService;
    
    @Test
    void content() {
    
    }
    
    
    @Test
    void test_ConditionalByNetworkMode() {
        networkService.execute();
    }
}
