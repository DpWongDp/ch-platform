package com.sn.platform.module.linkage.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * linkage 错误码枚举类
 *
 * linkage 系统，使用 1-001-000-000 段
 */
public interface ErrorCodeConstants {


    // ========== 场景联动 1_001_000_000 ==========
    ErrorCode SCENE_NOT_EXISTS = new ErrorCode(1_001_000_000, "场景联动不存在");

}
