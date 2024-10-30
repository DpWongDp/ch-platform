package com.sn.platform.module.energy.service;

import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static cn.hutool.core.lang.Assert.notNull;

/**
 * @author laona
 * @since 2024-10-29
 */
@Slf4j
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class NoTenantTest {
    
    @Autowired
    private AdminUserApi adminUserApi;
    
    /**
     * 测试远程调用，根据租户id获取流程默认处理人
     */
    @Test
    void test_getProcessInitiator() {
        TenantContextHolder.setTenantId(1845773991428771841L);
        AdminUserRespDTO user = adminUserApi.getProcessUser().getData();
        notNull(user, "user is null");
        notNull(user.getId(), "user id is null");
        log.info("[testProcessInitiator] user info: [{}]", user.getId());
    }
}
