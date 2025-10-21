package com.sn.platform.module.security.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * security 错误码枚举类
 *
 * security 系统，使用 1-001-000-000 段
 */
public interface ErrorCodeConstants {

    ErrorCode ALARM_EVENT_NOT_EXISTS = new ErrorCode(1_001_007_002, "不存在该数据，无法进行操作");

    ErrorCode ErrorCodeConstants = new ErrorCode(1_001_007_003, "不存在该数据，无法进行操作");
    ErrorCode TRAFFIC_RECORD_NOT_EXISTS = new ErrorCode(1_001_007_005, "不存在该数据，无法进行操作");

    ErrorCode PERSONNEL_GROUP_RELATION_NOT_EXISTS = new ErrorCode(1_001_008_001, "人员与人脸组关系不存在");
    ErrorCode PERSONNEL_NOT_EXISTS = new ErrorCode(1_001_008_004, "人员信息不存在");
    ErrorCode FACE_INFO_NOT_EXISTS = new ErrorCode(1_001_008_005, "人脸信息不存在");
    ErrorCode FACE_GROUP_NOT_EXISTS = new ErrorCode(1_001_008_006, "人脸组管理不存在");
    ErrorCode DEPLOY_DEVICE_RELATION_NOT_EXISTS = new ErrorCode(1_001_008_007, "人员与人脸组关系不存在");
    ErrorCode FACE_LIST_NOT_EXISTS = new ErrorCode(1_001_008_010, "人脸列不存在");

    ErrorCode VIDEO_BIND_NOT_EXISTS = new ErrorCode(1_001_008_011, "安全管理摄像绑定不存在");
    ErrorCode DEFAULT_VIDEO_BIND_NOT_EXISTS = new ErrorCode(1_001_008_012, "安全管理默认摄像选择不存在");

    ErrorCode CAR_RECORD_NOT_EXISTS = new ErrorCode(1_001_008_013, "车辆通行记录不存在");

    ErrorCode WEATHER_STATION_NOT_EXISTS = new ErrorCode(1_001_009_001, "气象站属性记录不存在");
    
    // ========== 黑白名单管理 1_001_010_001 ==========
    ErrorCode BLACKLIST_WHITELIST_NOT_EXISTS = new ErrorCode(1_001_010_001, "黑白名单管理不存在");

    ErrorCode ALARM_RULES_DO_NOT_EXISTS = new ErrorCode(1_001_012_001, "告警规则不存在");

    ErrorCode  ALARM_RULES_REPEAT = new ErrorCode(1_001_013_002, "告警规则重复");

    ErrorCode ALARM_DETAIL_RULES_NOT_EXISTS = new ErrorCode(1_001_014_001, "告警类型接收规则不存在");

    ErrorCode  ALARM_DETAIL_RULES_REPEAT = new ErrorCode(1_001_014_002, "告警类型接收规则重复");
    
    // ========== 告警处理人 1_001_015_001 ==========
    ErrorCode ALARM_HANDLER_NOT_EXISTS = new ErrorCode(1_001_015_001, "告警处理人不存在");
    ErrorCode ALARM_HANDLER_EXISTS = new ErrorCode(1_001_015_002, "该人员已经是告警处理人");

    // ========== 访客 1_001_016_001 ==========
    ErrorCode APPOINTMENT_NOT_EXISTS = new ErrorCode(1_001_016_001, "访客预约不存在");
    ErrorCode APPOINTMENT_FOLLOW_NOT_EXISTS = new ErrorCode(1_001_016_002, "预约随访人员不存在");
    ErrorCode VISIT_RECORD_NOT_EXISTS = new ErrorCode(1_001_016_003, "访客到访记录不存在");
    ErrorCode VISIT_RECORD_EXISTS = new ErrorCode(1_001_016_004, "访客已到访,请勿重复提交");
    ErrorCode APPOINTMENT_NOT_AUDIT = new ErrorCode(1_001_016_005, "预约未审批或审批失败");

    // ========== 告警 1_001_017_001 ==========
    ErrorCode ALARM_RECORD_NOT_EXISTS = new ErrorCode(1_001_017_001, "告警记录不存在");
    ErrorCode ALARM_ORDER_NOT_EXISTS = new ErrorCode(1_001_017_002, "告警工单不存在");
    ErrorCode ALARM_ORDER_EXISTS = new ErrorCode(1_001_017_002, "告警工单已存在");

    // ========== 停车场 1_001_018_001 ==========
    ErrorCode PARKING_INFO_NOT_EXISTS = new ErrorCode(1_001_018_001, "停车场信息不存在");
    ErrorCode PARKING_RECORD_NOT_EXISTS = new ErrorCode(1_001_018_002, "过车记录不存在");

}
