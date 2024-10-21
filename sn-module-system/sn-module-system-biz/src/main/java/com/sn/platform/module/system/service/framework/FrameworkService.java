package com.sn.platform.module.system.service.framework;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 组织架构同步Service接口
 * @date 2024/10/15
 */
public interface FrameworkService {

    /**
     * 获取集团信息
     */
    void importGroupInfo();

    /**
     * 获取部门信息
     */
    void importDeptInfo();

    /**
     * 获取角色信息
     */
    void importRoleInfo();

    /**
     * 获取用户信息
     */
    void importUserInfo();

}
