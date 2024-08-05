package com.sn.platform.module.risk.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * Risk 错误码枚举类
 * <p>
 * Risk 系统，使用 1-015-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== 风险-安全检查项目 1-015-001-000 ==========
    ErrorCode CHECK_PROJECT_NOT_EXISTS = new ErrorCode(1_015_001_000, "风险检查项目不存在");
    ErrorCode CHECK_PROJECT_EXISTS = new ErrorCode(1_015_001_001, "风险检查项目已存在");
    ErrorCode CHECK_PROJECT_NAME_EMPTY = new ErrorCode(1_015_001_002, "风险检查项目名称为空");
    ErrorCode CHECK_PROJECT_TYPE_ID_IS_NULL = new ErrorCode(1_015_001_003, "风险检查项目类型ID为null");
    ErrorCode CHECK_PROJECT_TYPE_NAME_EMPTY = new ErrorCode(1_015_001_004, "风险检查项目类型名称为空");
    ErrorCode CHECK_PROJECT_STANDARD_EMPTY = new ErrorCode(1_015_001_005, "风险检查项目标准为空");
    ErrorCode CHECK_PROJECT_STANDARD_TOO_LONG = new ErrorCode(1_015_001_006, "风险检查项目标准不能超200字") ;
    ErrorCode CHECK_PROJECT_LEVEL_IS_NULL = new ErrorCode(1_015_001_007, "风险检查项目等级为null");
    ErrorCode CHECK_PROJECT_CHECKBOX_EMPTY = new ErrorCode(1_015_001_008, "风险检查项目选择项为空");
    ErrorCode CHECK_PROJECT_INFO_EMPTY = new ErrorCode(1_015_001_008, "风险检查项目信息为空");
    ErrorCode INFO_NOT_EXISTS = new ErrorCode(1_015_001_009, "安全风险管理-风险清单不存在");
    ErrorCode REPORT_NOT_EXISTS = new ErrorCode(1_015_001_010, "风险评估报告不存在");
    ErrorCode ASSESS_TASK_RISK_NOT_EXISTS = new ErrorCode(1_015_001_011, "风险评估任务-风险清单不存在");
    ErrorCode ASSESS_TASK_NOT_EXISTS = new ErrorCode(1_015_001_012, "风险评估不存在");
    ErrorCode GRADED_CONTROL_NOT_EXISTS = new ErrorCode(1_015_001_013, "风险分级管控不存在");
    ErrorCode CHECK_PROJECT_INSPECT_BASIS_TOO_LONG = new ErrorCode(1_015_001_014, "风险检查项目检查依据不能超200字") ;
    ErrorCode CHECK_PROJECT_JUDGING_REFERENCE_TOO_LONG = new ErrorCode(1_015_001_015, "风险检查项目重大隐患判断依据不能超200字") ;
    ErrorCode CHECK_PROJECT_NAME_TOO_LONG = new ErrorCode(1_015_001_016, "风险检查项目名称不能超25字") ;

    // ========== 风险-检查类型 1-015-002-000 ==========
    ErrorCode CHECK_TYPE_NOT_EXISTS = new ErrorCode(1_015_002_000, "风险-检查类型不存在");

    // ========== 风险-检查 1-015-003-000 ==========
    ErrorCode FORM_INFO_NOT_EXISTS = new ErrorCode(1_015_003_000, "风险-检查不存在");
    ErrorCode FORM_INFO_PROJECT_EMPTY = new ErrorCode(1_015_003_000, "检查列表不能为空");

    // ========== 风险-项目检查表&检查项目关系 1-015-004-000 ==========
    ErrorCode FROM_PROJECT_BIND_NOT_EXISTS = new ErrorCode(1_015_004_000, "风险-项目检查表&检查项目关系不存在");
    ErrorCode FROM_PROJECT_BIND_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_015_004_001, "导入检查表数据不能为空!");
    ErrorCode FORM_INFO_BIND_EXISTS = new ErrorCode(1_015_004_002, "导入检查表数据已经存在!");
    ErrorCode FORM_INFO_BIND_NAME_EMPTY = new ErrorCode(1_015_004_003, "导入检查表名称不能为空!");
    ErrorCode FROM_INFO_BIND_CODE_EMPTY = new ErrorCode(1_015_004_004, "导入检查表编号不能为空!");
    ErrorCode FROM_INFO_BIND_ENABLED_IS_NULL = new ErrorCode(1_015_004_005, "导入检查表状态不能为空!");

    // ========== 风险-隐患整改 1-015-005-000 ==========
    ErrorCode REFORM_NOT_EXISTS = new ErrorCode(1_015_005_000, "风险-隐患整改不存在");

    // ========== 风险-隐患类型 1-015-006-000 ==========
    ErrorCode VULNERABILITY_TYPE_NOT_EXISTS = new ErrorCode(1_015_006_000, "风险-隐患类型不存在");

    // ========== 评估报告与清单绑定 1_015_007_000 ==========
    ErrorCode REPORT_RISK_NOT_EXISTS = new ErrorCode(1_015_007_000, "评估报告与清单绑定不存在");

    // ========== 安全风险管理-事故类型 1_015_008_000 ==========
    ErrorCode ACCIDENT_TYPE_NOT_EXISTS = new ErrorCode(1_015_008_000, "安全风险管理-事故类型不存在");

    // ========== 随手拍 1_015_009_000 ==========
    ErrorCode CASUAL_PHOTO_NOT_EXISTS = new ErrorCode(1_015_009_000, "随手拍不存在");
    ErrorCode CASUAL_PHOTO_USER_NOT_EXISTS = new ErrorCode(1_015_009_001, "用户不存在");
    ErrorCode CASUAL_PHOTO_PROCESS_CREATE_FAILURE = new ErrorCode(1_015_009_002, "流程创建失败");
    ErrorCode CASUAL_PHOTO_PROCESS_UPDATE_FAILURE = new ErrorCode(1_015_009_003, "流程更新失败");
    ErrorCode CASUAL_PHOTO_PROCESS_UPDATE_RESULT_EMPTY = new ErrorCode(1_015_009_004, "流程更新结果为空");
    ErrorCode CASUAL_PHOTO_PROCESS_CANNOT_UPDATE = new ErrorCode(1_015_009_005, "当前状态不允许更新");
    ErrorCode CASUAL_PHOTO_IS_NOT_JUDGE_MAN = new ErrorCode(1_015_009_006, "操作失败，当前用户不是隐患审核人");


    // ========== 安全检查计划 1_015_010_000 ==========
    ErrorCode INSPECT_PLAN_NOT_EXISTS = new ErrorCode(1_015_010_000, "安全检查计划不存在");
    ErrorCode INSPECT_PLAN_PROJECT_NOT_EXISTS = new ErrorCode(1_015_010_001, "安全检查项目不存在");
    ErrorCode INSPECT_PLAN_TASK_NOT_EXISTS = new ErrorCode(1_015_010_002, "检查计划任务不存在");
    ErrorCode INSPECT_PLAN_PROJECT_NOT_EMPTY = new ErrorCode(1_015_010_001, "安全检查项目不能为空");

    // ========== 安全检查计划&检查项目关系 1_015_011_000 ==========
    ErrorCode INSPECT_PLAN_BIND_NOT_EXISTS = new ErrorCode(1_015_011_000, "安全检查计划&检查项目关系不存在");

    // ========== 安全检查记录 1_015_012_000  ==========
    ErrorCode INSPECT_RECORD_NOT_EXISTS = new ErrorCode(1_015_012_000, "安全检查记录不存在");
    ErrorCode INSPECT_RECORD_CANNT_MODIFY_EXISTS = new ErrorCode(1_015_012_001, "已提交记录不可修改");

    // ========== 检查人员签到 1_015_013_000  ==========
    ErrorCode INSPECT_SIGN_IN_NOT_EXISTS = new ErrorCode(1_015_013_000, "检查人员签到不存在");
    ErrorCode INSPECT_SIGN_IN_CANNOT_MODIFY_EXISTS = new ErrorCode(1_015_013_001, "当前记录不能修改签名");

    // ========== 隐患处理 1_015_014_000 ==========
    ErrorCode VULNERABILITY_HANDLING_NOT_EXISTS = new ErrorCode(1_015_014_000, "隐患处理不存在");
    ErrorCode VULNERABILITY_HANDLING_PROCESS_CREATE_FAILURE = new ErrorCode(1_015_014_001, "流程创建失败");
    ErrorCode VULNERABILITY_HANDLING_PROCESS_UPDATE_FAILURE = new ErrorCode(1_015_014_002, "流程更新失败");
    ErrorCode VULNERABILITY_HANDLING_PROCESS_UPDATE_RESULT_EMPTY = new ErrorCode(1_015_014_003, "流程更新结果为空");

    // ========== 风险评估任务 1_015_015_000 ==========
    ErrorCode ASSESS_TASK_RISK_NOT_ALL_AUDIT = new ErrorCode(1_015_015_000, "当前还存在风险评估任务未审核结束不能提交");

    // ========== 检查计划定时任务 1_015_016_000 ==========
    ErrorCode INSPECT_PLAN_JOB_NOT_EXISTS = new ErrorCode(1_015_016_000, "检查计划定时任务不存在");
    ErrorCode INSPECT_PLAN_JOB_EXPRESSION_ERROR = new ErrorCode(1_015_016_001, "检查计划定时任务表达式错误");

    // ========== 隐患汇总记录 1_015_017_000==========
    ErrorCode VULNERABILITY_RECORD_NOT_EXISTS = new ErrorCode(1_015_017_000, "隐患汇总记录不存在");

    // ========== 风险评估方法 1_015_018_000 ==========
    ErrorCode ASSESSMENT_METHOD_LEVEL_NOT_EXISTS = new ErrorCode(1_015_018_000, "风险评估方法不存在");
    // ========== 风险评估方法分值 1_015_019_000 ==========
    ErrorCode ASSESSMENT_METHOD_SCORE_NOT_EXISTS = new ErrorCode(1_015_019_000, "风险评估方法分值不存在");

    // ========== result ==========
    ErrorCode ASSESSMENTS_REPORT_NOT_EXISTS = new ErrorCode(1_015_020_000, "风险研判库报告不存在");
    
    // 网络模式 1_015_021_000
    ErrorCode UNKNOWN_NETWORK_MODE = new ErrorCode(1_015_021_000, "未知网络模式");
    // ORM 操作
    ErrorCode UNKNOWN_ORM_MAPPER_CLASS = new ErrorCode(1_015_022_000, "没有这个 Mapper 接口");
    ErrorCode UNKNOWN_ORM_ENTITY_CLASS = new ErrorCode(1_015_022_001, "没有这个 EntityDO");
    ErrorCode UNKNOWN_ORM_TABLE_NAME = new ErrorCode(1_015_022_002, "没有这个表名");
    ErrorCode NONSUPPORT_OPERATE_RECORD = new ErrorCode(1_015_022_003, "当前数据不允许操作");
    
    ErrorCode UNKNOWN_OPERATION = new ErrorCode(1_015_022_004, "未知动作，仅支持 insert/update/delete");
    
    // ========== 安全检查记录关系 1_015_023_004 ==========
    ErrorCode INSPECT_RECORD_PROJECT_BIND_NOT_EXISTS = new ErrorCode(1_015_023_004, "安全检查记录关系不存在");
    
}
