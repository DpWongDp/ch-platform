package com.sn.platform.module.rules.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * 规则引擎错误码常量
 * @author laona
 * @since 2023/11/22
 */
public interface ErrorCodeConstants {
    
    
    // ========== 规格引擎EL表达式 1_019_001_001 ==========
    ErrorCode EL_TABLE_NOT_EXISTS = new ErrorCode(1_019_001_001, "规格引擎EL表达式不存在");
    
    // ========== 规则引擎脚本节点 1_019_002_001 ==========
    ErrorCode SCRIPT_NODE_TABLE_NOT_EXISTS = new ErrorCode(1_019_002_001, "规则引擎脚本节点不存在");
    
    ErrorCode RULE_NOT_EXISTS = new ErrorCode(1_019_003_001, "规则不存在");
    ErrorCode RULE_DEVICE_CODE_NOT_BLANK = new ErrorCode(1_019_003_002, "设备编号不能为空");
    
    // ========== 规则告警类型 1_019_004_001 ==========
    ErrorCode ALARM_TYPE_NOT_EXISTS = new ErrorCode(1_019_004_001, "规则告警类型不存在");
    
    // ========== 规则配置和规则参数关系 1_019_005_001 ==========
    ErrorCode CONFIG_RULE_BIND_NOT_EXISTS = new ErrorCode(1_019_005_001, "规则配置和规则参数关系不存在");
    
    // ========== MES生产工艺 1_019_0056_001 ==========
    ErrorCode MANUFACTURING_TECHNIQUE_NOT_EXISTS = new ErrorCode(1_019_006_001, "MES生产工艺不存在");
    
    // ========== 告警规则配置 1_019_007_001 ==========
    ErrorCode RULE_CONFIG_NOT_EXISTS = new ErrorCode(1_019_007_001, "告警规则配置不存在");
    
    // ========== 生产工艺 1_019_008_001 ==========
    ErrorCode TECHNIQUE_NOT_EXISTS = new ErrorCode(1_019_008_001, "生产工艺不存在");
    
    // ========== 生产工艺设备 1_019_009_001 ==========
    ErrorCode TECHNIQUE_DEVICE_NOT_EXISTS = new ErrorCode(1_019_009_001, "生产工艺设备不存在");
    
    // ========== 生产工艺物量 1_019_010_001 ==========
    ErrorCode TECHNIQUE_VOLUME_NOT_EXISTS = new ErrorCode(1_019_010_001, "生产工艺物量不存在");
    
    // ========== 规则配置执行记录 1_019_011_001 ==========
    ErrorCode RULE_EXECUTE_NOT_EXISTS = new ErrorCode(1_019_011_001, "规则配置执行记录不存在");
    
    // ========== 设备规则 1_019_012_001 ==========
    ErrorCode DEVICE_RULE_NOT_EXISTS = new ErrorCode(1_019_012_001, "设备规则不存在");
    
    // ========== 设备规则绑定关系 1_019_013_001 ==========
    ErrorCode DEVICE_RULE_BIND_NOT_EXISTS = new ErrorCode(1_019_013_001, "设备规则绑定关系不存在");
}
