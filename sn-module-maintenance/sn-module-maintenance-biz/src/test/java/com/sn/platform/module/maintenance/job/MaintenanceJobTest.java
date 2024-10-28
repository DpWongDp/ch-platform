package com.sn.platform.module.maintenance.job;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 巡检维保测试类
 * @date 2024/10/25
 */
@SpringBootTest
public class MaintenanceJobTest {

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 测试远程调用，根据租户id获取流程默认处理人
     */
    @Test
    void testProcessInitiator(){
        AdminUserRespDTO user = adminUserApi.getProcessUser().getData();
        if (ObjectUtil.isNotNull(user)){
            System.out.println(user.getId());
        }
    }
}
