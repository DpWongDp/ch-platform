package com.sn.platform.module.assets.framework.datapermission.config;

import com.sn.platform.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * system 模块的数据权限 Configuration
 *
 * @author ""
 */
@Configuration(proxyBeanMethods = false)
public class DataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer sysDeptDataPermissionRuleCustomizer() {
        return rule -> {
            // dept
//            rule.addDeptColumn(AdminUserDO.class);
//            rule.addDeptColumn(DeptDO.class, "id");
            // user
//            rule.addUserColumn(AdminUserDO.class, "id");
        };
    }

}
