package com.sn.platform.module.infra.enums;

/**
 * Infra 字典类型的枚举类
 *
 * @author 芋道源码
 */
public interface DictTypeConstants {

    String JOB_STATUS = "infra_job_status"; // 定时任务状态的枚举
    String JOB_LOG_STATUS = "infra_job_log_status"; // 定时任务日志状态的枚举

    String API_ERROR_LOG_PROCESS_STATUS = "infra_api_error_log_process_status"; // API 错误日志的处理状态的枚举

    String CONFIG_TYPE = "infra_config_type"; // 参数配置类型
    String BOOLEAN_STRING = "infra_boolean_string"; // Boolean 是否类型

    String OPERATE_TYPE = "infra_operate_type"; // 操作类型

    String ALARM_LEVEL = "alarm_rules_level"; // 告警级别

    String ALARM_TYPE_RULE = "alarm_type_rule"; // 告警类型

    String ALARM_RECORD_STATUS = "alarm_record_status"; // 处理状态

    String ALARM_HANDLE_RESULT = "alarm_handle_result"; // 处理结果

    String ALARM_RULE_TYPE = "alarm_rule_type"; // 设备规则引擎告警类型
}
