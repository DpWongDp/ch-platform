package com.sn.platform.module.knowl.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 *
 * knowl 系统，使用 1-014-000-000 段
 * @author LLD
 * @date 2023/10/20
 */
public interface ErrorCodeConstants {

    // ========== 参数配置 1-014-000-000 ==========
    ErrorCode LAWS_NOT_EXISTS = new ErrorCode(1_014_000_000, "安全知识法规库不存在");
    ErrorCode RISK_NOT_EXISTS = new ErrorCode(1_014_000_001, "安全知识行业风险库不存在");
    ErrorCode INCIDENT_NOT_EXISTS = new ErrorCode(1_014_000_002, "安全知识事故案例库不存在");
    ErrorCode VULNERABILITY_NOT_EXISTS = new ErrorCode(1_014_000_003, "安全知识库隐患库不存在");
    ErrorCode TRAIN_COURSEWARE_NOT_EXISTS = new ErrorCode(1_014_000_004, "培训课件不存在");
    ErrorCode TRAIN_PAPERS_NOT_EXISTS = new ErrorCode(1_014_000_005, "培训试卷不存在");
    ErrorCode TRAIN_QUESTION_NOT_EXISTS = new ErrorCode(1_014_000_006, "培训题库不存在");
    ErrorCode EXAMINE_INFO_NOT_EXISTS = new ErrorCode(1_014_000_007, "培训考试计划不存在");
    ErrorCode EXAMINE_USER_BIND_NOT_EXISTS = new ErrorCode(1_014_000_008, "考试用户绑定不存在");
    ErrorCode TRAIN_INFO_NOT_EXISTS = new ErrorCode(1_014_000_009, "培训计划不存在");
    ErrorCode TRAIN_USER_BIND_NOT_EXISTS = new ErrorCode(1_014_000_010, "培训用户不存在");
    ErrorCode EXAMINE_USER_BIND_NOT_EXISTS_OR_NOT_EXAMINE = new ErrorCode(1_014_000_011, "用户未进行考核，不给与导出");
    ErrorCode OTHERS_NOT_EXISTS = new ErrorCode(1_014_000_012, "安全知识其他库不存在");

    // ========== 培训相关校验 1-014-001-000 ==========
    ErrorCode TARIN_QUESTION_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_014_001_000, "导入题库数据不能为空!");
    ErrorCode TARIN_QUESTION_NAME_IS_EMPTY = new ErrorCode(1_014_001_001, "导入题库题目为空或者题目过长");
    ErrorCode TARIN_QUESTION_TYPE_IS_EMPTY = new ErrorCode(1_014_001_002, "导入题库类型不能为空!");
    ErrorCode TARIN_QUESTION_ANSWER_IS_EMPTY = new ErrorCode(1_014_001_003, "导入题库答案不能为空!");
    ErrorCode TARIN_QUESTION_CORRECT_ANSWER_IS_EMPTY = new ErrorCode(1_014_001_004, "导入题库正确答案不能为空!");

}
