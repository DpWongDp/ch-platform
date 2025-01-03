package com.sn.platform.module.security.service.job;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: {@link SynchronizeTenantIdServiceImpl} 的单元测试类
 * @date 2025/1/2
 */
@Slf4j
@SpringBootTest
public class SynchronizeTenantIdServiceImplTest {

    @Resource
    private SynchronizeTenantIdService synchronizeTenantIdService;

    @Test
    void testSynchronizeTenantIdJob(){
        synchronizeTenantIdService.synchronizeTenantIdJob();
    }

}
