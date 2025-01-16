package com.sn.platform.module.rule.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * 规则引擎错误码常量
 * @author laona
 * @since 2024年9月29日
 */
public interface ErrorCodeConstants {
    
    // ========== 规则设备 1_019_002_001 ==========
    ErrorCode TRIGGER_NOT_EXISTS = new ErrorCode(1_019_001_001, "规则设备不存在");
    
    // ========== 规则触发条件 1_019_002_001 ==========
    ErrorCode TERM_NOT_EXISTS = new ErrorCode(1_019_002_001, "规则触发条件不存在");
    
    // ========== 规则 1_019_003_001 ==========
    ErrorCode INFO_NOT_EXISTS = new ErrorCode(1_019_003_001, "规则不存在");
    
    // ========== 规则告警类型 1_019_004_001 ==========
    ErrorCode NOTICE_TYPE_NOT_EXISTS = new ErrorCode(1_019_004_001, "规则告警类型不存在");
    
    // ========== 告警级别 1_019_005_001 ==========
    ErrorCode NOTICE_LEVEL_NOT_EXISTS = new ErrorCode(1_019_005_001, "告警级别不存在");

    // ========== 场景信息 1_019_006_001 ==========
    ErrorCode SCENE_NOT_EXISTS = new ErrorCode(1_019_006_001, "场景信息不存在");

    // ========== 场景执行器 1_019_007_001 ==========
    ErrorCode SCENE_ACTION_NOT_EXISTS = new ErrorCode(1_019_007_001, "场景执行器不存在");

    // ========== 场景触发器 1_019_008_001 ==========
    ErrorCode SCENE_TRIGGER_NOT_EXISTS = new ErrorCode(1_019_008_001, "场景触发器不存在");

}
