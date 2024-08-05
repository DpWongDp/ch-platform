package com.sn.platform.module.cockpit.enums;

/**
 * cockpit 字典类型的枚举类
 *
 * @author ""
 */
public interface DictTypeConstants {

    String REDIS_TIMEOUT_TYPE = "event_redis_timeout_type"; // Redis 超时类型

    String JOB_STATUS = "event_job_status"; // 定时任务状态的枚举
    String JOB_LOG_STATUS = "event_job_log_status"; // 定时任务日志状态的枚举

    String API_ERROR_LOG_PROCESS_STATUS = "event_api_error_log_process_status"; // API 错误日志的处理状态的枚举

    String CONFIG_TYPE = "event_config_type"; // 参数配置类型
    String BOOLEAN_STRING = "event_boolean_string"; // Boolean 是否类型
    String EVENT_TYPE = "event_type"; // 事件类型

    String EVENT_STATUS = "event_status";//事件状态
    String IS_ORDER = "is_order";//是否生成工单
}
