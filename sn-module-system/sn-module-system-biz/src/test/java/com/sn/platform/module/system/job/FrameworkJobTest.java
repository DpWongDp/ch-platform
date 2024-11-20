package com.sn.platform.module.system.job;

import com.sn.platform.module.system.service.framework.FrameworkService;
import com.sn.platform.module.system.util.flyrise.FlayRiseHttpUtils;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


/**
 * @author wangyusi
 * @version 1.0
 * @description: 同步组织架构测试类
 * @date 2024/9/29
 */
@SpringBootTest
public class FrameworkJobTest {

    @Resource
    private FrameworkInformationImportJob job;

    @Resource
    private FlayRiseHttpUtils flyRiseFlayRiseHttpUtils;

    @Resource
    private FrameworkService frameworkService;

    @Test
    void testGroupJob(){job.importGroupInfoJob();}

    @Test
    void testDeptJob(){
        job.importDeptInfoJob();
    }

    @Test
    void testRoleJob(){
        job.importRoleInfoJob();
    }

    @Test
    void testUserJob(){job.importUserInfoJob();}

    @Test
    void testToken(){
        String token = flyRiseFlayRiseHttpUtils.getToken();
        System.out.println(token);
    }

    @Test
    void testGroup(){
        frameworkService.importGroupInfo();
    }

    @Test
    void testDept(){frameworkService.importDeptInfo();}

    @Test
    void testRole(){frameworkService.importRoleInfo();}

    @Test
    void testUser(){frameworkService.importUserInfo();}

}
