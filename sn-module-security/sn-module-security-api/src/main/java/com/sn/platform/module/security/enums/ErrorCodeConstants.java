package com.sn.platform.module.security.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * security 错误码枚举类
 *
 * security 系统，使用 1-001-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== 参数配置 1-001-000-000 ==========
    ErrorCode CONFIG_NOT_EXISTS = new ErrorCode(1_001_000_001, "参数配置不存在");
    ErrorCode CONFIG_KEY_DUPLICATE = new ErrorCode(1_001_000_002, "参数配置 key 重复");
    ErrorCode CONFIG_CAN_NOT_DELETE_SYSTEM_TYPE = new ErrorCode(1_001_000_003, "不能删除类型为系统内置的参数配置");
    ErrorCode CONFIG_GET_VALUE_ERROR_IF_VISIBLE = new ErrorCode(1_001_000_004, "获取参数配置失败，原因：不允许获取不可见配置");

    // ========== 定时任务 1-001-001-000 ==========
    ErrorCode JOB_NOT_EXISTS = new ErrorCode(1_001_001_000, "定时任务不存在");
    ErrorCode JOB_HANDLER_EXISTS = new ErrorCode(1_001_001_001, "定时任务的处理器已经存在");
    ErrorCode JOB_CHANGE_STATUS_INVALID = new ErrorCode(1_001_001_002, "只允许修改为开启或者关闭状态");
    ErrorCode JOB_CHANGE_STATUS_EQUALS = new ErrorCode(1_001_001_003, "定时任务已经处于该状态，无需修改");
    ErrorCode JOB_UPDATE_ONLY_NORMAL_STATUS = new ErrorCode(1_001_001_004, "只有开启状态的任务，才可以修改");
    ErrorCode JOB_CRON_EXPRESSION_VALID = new ErrorCode(1_001_001_005, "CRON 表达式不正确");

    // ========== API 错误日志 1-001-002-000 ==========
    ErrorCode API_ERROR_LOG_NOT_FOUND = new ErrorCode(1_001_002_000, "API 错误日志不存在");
    ErrorCode API_ERROR_LOG_PROCESSED = new ErrorCode(1_001_002_001, "API 错误日志已处理");

    // ========= 文件相关 1-001-003-000 =================
    ErrorCode FILE_PATH_EXISTS = new ErrorCode(1_001_003_000, "文件路径已存在");
    ErrorCode FILE_NOT_EXISTS = new ErrorCode(1_001_003_001, "文件不存在");
    ErrorCode FILE_IS_EMPTY = new ErrorCode(1_001_003_002, "文件为空");

    // ========== 代码生成器 1-001-004-000 ==========
    ErrorCode CODEGEN_TABLE_EXISTS = new ErrorCode(1_003_001_000, "表定义已经存在");
    ErrorCode CODEGEN_IMPORT_TABLE_NULL = new ErrorCode(1_003_001_001, "导入的表不存在");
    ErrorCode CODEGEN_IMPORT_COLUMNS_NULL = new ErrorCode(1_003_001_002, "导入的字段不存在");
    ErrorCode CODEGEN_TABLE_NOT_EXISTS = new ErrorCode(1_003_001_004, "表定义不存在");
    ErrorCode CODEGEN_COLUMN_NOT_EXISTS = new ErrorCode(1_003_001_005, "字段义不存在");
    ErrorCode CODEGEN_SYNC_COLUMNS_NULL = new ErrorCode(1_003_001_006, "同步的字段不存在");
    ErrorCode CODEGEN_SYNC_NONE_CHANGE = new ErrorCode(1_003_001_007, "同步失败，不存在改变");
    ErrorCode CODEGEN_TABLE_INFO_TABLE_COMMENT_IS_NULL = new ErrorCode(1_003_001_008, "数据库的表注释未填写");
    ErrorCode CODEGEN_TABLE_INFO_COLUMN_COMMENT_IS_NULL = new ErrorCode(1_003_001_009, "数据库的表字段({})注释未填写");

    // ========== 字典类型（测试）1-001-005-000 ==========
    ErrorCode TEST_DEMO_NOT_EXISTS = new ErrorCode(1_001_005_000, "测试示例不存在");

    // ========== 文件配置 1-001-006-000 ==========
    ErrorCode FILE_CONFIG_NOT_EXISTS = new ErrorCode(1_001_006_000, "文件配置不存在");
    ErrorCode FILE_CONFIG_DELETE_FAIL_MASTER = new ErrorCode(1_001_006_001, "该文件配置不允许删除，原因：它是主配置，删除会导致无法上传文件");

    // ========== 数据源配置 1-001-007-000 ==========
    ErrorCode DATA_SOURCE_CONFIG_NOT_EXISTS = new ErrorCode(1_001_007_000, "数据源配置不存在");
    ErrorCode DATA_SOURCE_CONFIG_NOT_OK = new ErrorCode(1_001_007_001, "数据源配置不正确，无法进行连接");

    ErrorCode ALARM_EVENT_NOT_EXISTS = new ErrorCode(1_001_007_002, "不存在该数据，无法进行操作");

    ErrorCode ErrorCodeConstants = new ErrorCode(1_001_007_003, "不存在该数据，无法进行操作");
    ErrorCode CENTER_NOT_EXISTS = new ErrorCode(1_001_007_004, "不存在该数据，无法进行操作");
    ErrorCode TRAFFIC_RECORD_NOT_EXISTS = new ErrorCode(1_001_007_005, "不存在该数据，无法进行操作");

    ErrorCode SAFE_GROUP_MEMBER_BIND_NOT_EXISTS = new ErrorCode(1_001_007_006, "人员与用户关系不存在");

    ErrorCode SAFE_GROUP_MEMBER_NOT_EXISTS = new ErrorCode(1_001_007_007, "人员组不存在");
    ErrorCode SAFE_PERSON_NOT_EXISTS = new ErrorCode(1_001_007_008, "人员信息维护不存在");
    ErrorCode PERSONNEL_GROUP_RELATION_NOT_EXISTS = new ErrorCode(1_001_008_001, "人员与人脸组关系不存在");
    ErrorCode PERSONNEL_WHITELIST_NOT_EXISTS = new ErrorCode(1_001_008_002, "白名单组信息不存在");
    ErrorCode PERSONNEL_BLACKLIST_NOT_EXISTS = new ErrorCode(1_001_008_003, "黑名单组信息不存在");
    ErrorCode PERSONNEL_NOT_EXISTS = new ErrorCode(1_001_008_004, "人员信息不存在");
    ErrorCode FACE_INFO_NOT_EXISTS = new ErrorCode(1_001_008_005, "人脸信息不存在");
    ErrorCode FACE_GROUP_NOT_EXISTS = new ErrorCode(1_001_008_006, "人脸组管理不存在");
    ErrorCode DEPLOY_DEVICE_RELATION_NOT_EXISTS = new ErrorCode(1_001_008_007, "人员与人脸组关系不存在");
    ErrorCode BLACKLIST_NOT_EXISTS = new ErrorCode(1_001_008_008, "黑名单组不存在");
    ErrorCode WHITELIST_NOT_EXISTS = new ErrorCode(1_001_008_009, "白名单不存在");
    ErrorCode FACE_LIST_NOT_EXISTS = new ErrorCode(1_001_008_010, "人脸列不存在");

    ErrorCode VIDEO_BIND_NOT_EXISTS = new ErrorCode(1_001_008_011, "安全管理摄像绑定不存在");
    ErrorCode DEFAULT_VIDEO_BIND_NOT_EXISTS = new ErrorCode(1_001_008_012, "安全管理默认摄像选择不存在");

    ErrorCode CAR_RECORD_NOT_EXISTS = new ErrorCode(1_001_008_013, "车辆通行记录不存在");

    ErrorCode CAR_RECORD_REPEAT = new ErrorCode(1_001_008_013, "车辆通行记录不存在重复无需操作！");

    ErrorCode TRAFFIC_RECORD_REPEAT = new ErrorCode(1_001_008_013, "人员通行记录不存在重复无需操作！");
    ErrorCode WEATHER_STATION_NOT_EXISTS = new ErrorCode(1_001_009_001, "气象站属性记录不存在");
    
    // ========== 黑白名单管理 1_001_010_001 ==========
    ErrorCode BLACKLIST_WHITELIST_NOT_EXISTS = new ErrorCode(1_001_010_001, "黑白名单管理不存在");

    ErrorCode ALARM_PARAM_DO_NOT_EXISTS = new ErrorCode(1_001_011_001, "告警参数不存在");

    ErrorCode ALARM_PARAM_REPEAT = new ErrorCode(1_001_011_002, "告警等级重复");

    ErrorCode ALARM_RULES_DO_NOT_EXISTS = new ErrorCode(1_001_012_001, "告警规则不存在");

    ErrorCode  ALARM_RULES_REPEAT = new ErrorCode(1_001_013_002, "告警规则重复");

    ErrorCode ALARM_DETAIL_RULES_NOT_EXISTS = new ErrorCode(1_001_014_001, "告警类型接收规则不存在");

    ErrorCode  ALARM_DETAIL_RULES_REPEAT = new ErrorCode(1_001_014_002, "告警类型接收规则重复");
    
    // ========== 告警处理人 1_001_015_001 ==========
    ErrorCode ALARM_HANDLER_NOT_EXISTS = new ErrorCode(1_001_015_001, "告警处理人不存在");

    // ========== 告警处理人 1_001_016_001 ==========
    ErrorCode APPOINTMENT_NOT_EXISTS = new ErrorCode(1_001_016_001, "访客预约不存在");
    ErrorCode APPOINTMENT_FOLLOW_NOT_EXISTS = new ErrorCode(1_001_016_002, "预约随访人员不存在");
    ErrorCode VISIT_RECORD_NOT_EXISTS = new ErrorCode(1_001_016_003, "访客到访记录不存在");
    ErrorCode VISIT_RECORD_EXISTS = new ErrorCode(1_001_016_004, "访客已到访,请勿重复提交");
    ErrorCode APPOINTMENT_NOT_AUDIT = new ErrorCode(1_001_016_005, "预约未审批或审批失败");
}
