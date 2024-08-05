package com.sn.platform.module.emergency.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode SUPPLIES_NOT_EXISTS = new ErrorCode(1_016_003_003,"应急物资不存在");
    ErrorCode TEAM_NOT_EXISTS = new ErrorCode(1_016_003_004, "应急队伍不存在");
    ErrorCode PROPOSAL_NOT_EXISTS = new ErrorCode(1_016_003_005, "应急预案管理不存在");

    ErrorCode TEAM_USER_NOT_EXISTS = new ErrorCode(1_016_003_006, "应急队伍关联人员不存在");
    ErrorCode PROPOSAL_USER_NOT_EXISTS = new ErrorCode(1_016_003_007, "应急预案关联人员不存在");
    ErrorCode  DRILL_PLAN_NOT_EXISTS = new ErrorCode(1_016_003_008, "应急演练计划管理不存在");
    ErrorCode  DRILL_LOGS_NOT_EXISTS = new ErrorCode(1_016_003_009, "应急演练记录管理不存在");
    ErrorCode  PROPOSAL_CODE_REPEAT = new ErrorCode(1_016_003_010, "应急预案编号重复");
    ErrorCode  DRILL_PLAN_LOG_EXISTS = new ErrorCode(1_016_003_011, "该演练计划已生成记录，不可删除");
}
