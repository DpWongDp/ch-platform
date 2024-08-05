package com.sn.platform.module.risk.enums;

/**
 * Risk 字典类型的枚举类
 *
 * @author ""
 */
public interface DictTypeConstants {

    String REDIS_TIMEOUT_TYPE = "risk_redis_timeout_type"; // Redis 超时类型

    String JOB_STATUS = "risk_job_status"; // 定时任务状态的枚举
    String JOB_LOG_STATUS = "risk_job_log_status"; // 定时任务日志状态的枚举

    String API_ERROR_LOG_PROCESS_STATUS = "risk_api_error_log_process_status"; // API 错误日志的处理状态的枚举

    String TIME_LIMIT_TYPE = "risk_time_limit"; // 整改时间限制
    String BOOLEAN_STRING = "risk_boolean_string"; // Boolean 是否类型

    /**
     * 事故案例类型
     */
    String KNOWL_INCIDENT_TYPE = "knowl_incident_type";
    /**
     * 安全风险因素
     */
    String RISK_SECURITY_FACTOR = "risk_security_factor";
    /**
     * 风险等级
     */
    String RISK_LEVEL = "risk_level";
    /**
     * 风险范围类型
     */
    String RISK_RANGE_TYPE = "risk_range_type";
    /**
     * 隐患级别
     */
    String RISK_TROUBLE_LEVEL = "risk_trouble_level";
}
