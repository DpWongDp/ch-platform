package com.sn.platform.module.building.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * meeting 错误码枚举类
 *
 * meeting 系统，使用 1-001-000-000 段
 */
public interface ErrorCodeConstants {


    ErrorCode MEETING_NOT_EXISTS = new ErrorCode(1_001_000_001, "会议室信息管理不存在");

    ErrorCode DEVICE_NOT_EXISTS = new ErrorCode(1_001_000_002, "会议室设备绑定关系不存在");

    ErrorCode ORDER_NOT_EXISTS = new ErrorCode(1_001_000_003, "会议室预约不存在");

    ErrorCode ORDER_IS_BOOK = new ErrorCode(1_001_000_004, "该时间段已经有预约了！");

    // ========== 信息发布节目 1_001_001_001 ==========
    ErrorCode METADATA_SHOW_NOT_EXISTS = new ErrorCode(1_001_001_001, "信息发布节目不存在");
    ErrorCode METADATA_SHOW_CREATE_LIST_NOT_NULL = new ErrorCode(1_001_001_002, "信息发布节目列表不能为空");
}
