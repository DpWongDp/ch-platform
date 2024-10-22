package com.sn.platform.framework.tenant.core.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 租户网络过滤器忽略路径枚举类
 * @date 2024/10/22
 */
@Getter
@AllArgsConstructor
public enum TenantWebFilterIgnoreUrlConstants {

    /**
     * 多租户查询接口url
     */
    TENANT_AND_CHILD_URL("/rpc-api/system/tenant/tenant-children-id-list","RPC-查询当前租户及其子租户列表接口url")
    ;
    private String url;

    private String name;
}