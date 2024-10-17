package com.sn.platform.module.visitor.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * visitor 错误码枚举类
 *
 * visitor 系统，使用 1-030-000-000 段
 */
public interface ErrorCodeConstants {

    ErrorCode APPOINTMENT_NOT_EXISTS = new ErrorCode(1_030_000_001, "访客预约不存在");
    ErrorCode APPOINTMENT_FOLLOW_NOT_EXISTS = new ErrorCode(1_030_000_002, "预约随访人员不存在");
    ErrorCode VISIT_RECORD_NOT_EXISTS = new ErrorCode(1_030_000_003, "访客到访记录不存在");
    ErrorCode VISIT_RECORD_EXISTS = new ErrorCode(1_030_000_003, "访客已到访,请勿重复提交");
    ErrorCode APPOINTMENT_NOT_AUDIT = new ErrorCode(1_030_000_004, "预约未审批或审批失败");

}
