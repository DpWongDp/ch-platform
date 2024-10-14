package com.sn.platform.module.system.job;

import com.sn.platform.module.system.util.flyrise.HttpUtils;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/9/29
 */
@SpringBootTest
public class FrameworkJobTest {

    @Resource
    private FrameworkInformationImportJob job;

    @Resource
    private HttpUtils flyRiseHttpUtils;

    @Test
    void testJobFinal(){
        job.importFrameworkInfoJob();
    }

    @Test
    void testGroup(){job.importFrameworkInfoJob();}

    @Test
    void testDept(){
        job.importDeptInfoJob();
    }

    @Test
    void testRole(){
        job.importRoleInfoJob();
    }

    @Test
    void testUser(){job.importUserInfoJob();}

    @Test
    void testToken(){
        String token = flyRiseHttpUtils.getToken();
    }


}
