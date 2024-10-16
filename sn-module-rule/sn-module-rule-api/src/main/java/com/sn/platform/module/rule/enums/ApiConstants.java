package com.sn.platform.module.rule.enums;

import com.sn.platform.framework.common.enums.RpcConstants;

/**
 * API 相关的枚举
 *
 * @author laona
 * @since 2024年9月29日
 */
public class ApiConstants {

    /**
     * 服务名
     *
     * 注意，需要保证和 spring.application.name 保持一致
     */
    public static final String NAME = "rule-server";

    public static final String PREFIX = RpcConstants.RPC_API_PREFIX + "/rule";

    public static final String VERSION = "1.0.0";

}
