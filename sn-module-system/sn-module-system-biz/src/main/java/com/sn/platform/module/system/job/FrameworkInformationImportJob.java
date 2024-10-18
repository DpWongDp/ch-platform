package com.sn.platform.module.system.job;

import com.sn.platform.module.system.service.framework.FrameworkService;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 飞企架构信息导入job
 * @date 2024/9/29
 */
@Component
@Slf4j
public class FrameworkInformationImportJob {

    @Resource
    private FrameworkService frameworkService;

    /**
     * 获取集团信息job
     * 执行的cron : 0 0 * * * ? 每隔1个小时执行一次
     */
    @XxlJob("importGroupInfoJob")
    public void importGroupInfoJob(){
        frameworkService.importGroupInfo();
    }

    /**
     * 定时更新部门信息
     * 执行的cron : 0 0 * * * ? 每隔1个小时执行一次
     */
    @XxlJob("importDeptInfoJob")
     public void importDeptInfoJob(){
        frameworkService.importDeptInfo();
    }


    /**
     * 定时更新角色信息
     * 执行的cron : 0 0 * * * ? 每隔1个小时执行一次
     */
    @XxlJob("importRoleInfoJob")
    public void importRoleInfoJob(){
        frameworkService.importRoleInfo();
    }

    /**
     * 定时更新用户信息
     * 执行的cron : 0 0 * * * ? 每隔1个小时执行一次
     */
    @XxlJob("importUserInfoJob")
    public void importUserInfoJob(){
        frameworkService.importUserInfo();
    }


}
