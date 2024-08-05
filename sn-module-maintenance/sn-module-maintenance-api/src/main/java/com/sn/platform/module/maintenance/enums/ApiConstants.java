package com.sn.platform.module.maintenance.enums;

import com.sn.platform.framework.common.enums.RpcConstants;
/**
 * API 相关的枚举
 *
 * @author ""
 */
public interface ApiConstants {
    /**
     * 服务名
     *
     * 注意，需要保证和 spring.application.name 保持一致
     */
    public static final String NAME = "maintenance-server";

    public static final String  PREFIX = RpcConstants.RPC_API_PREFIX +  "/maintenance";

    public static final String VERSION = "1.0.0";

}
