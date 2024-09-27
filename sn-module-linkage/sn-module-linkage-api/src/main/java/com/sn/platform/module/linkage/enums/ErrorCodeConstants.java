package com.sn.platform.module.linkage.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * linkage 错误码枚举类
 *
 * linkage 系统，使用 1-001-000-000 段
 */
public interface ErrorCodeConstants {

    ErrorCode LINKAGE_RULES_NOT_EXISTS = new ErrorCode(1_001_000_001, "规则不存在");

    ErrorCode LINKAGE_RULES_ACTION_NOT_EXISTS = new ErrorCode(1_001_000_002, "设备联动动作执行不存在");

    ErrorCode LINKAGE_SCENE_NOT_EXISTS = new ErrorCode(1_001_000_003, "场景不存在");

    ErrorCode CRON_EXPRESSION_IS_ILLEGAL = new ErrorCode(1_001_000_004, "Cron表达式不合法");

    ErrorCode SCENE_BIND_IS = new ErrorCode(1_001_000_005, "场景已被绑定，请删除定时配置或者混合场景绑定后再试！");

}
