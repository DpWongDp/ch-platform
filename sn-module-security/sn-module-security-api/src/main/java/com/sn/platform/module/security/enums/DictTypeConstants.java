package com.sn.platform.module.security.enums;

/**
 * security 字典类型的枚举类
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


    String IN_AND_OUT_TYPE = "enter_type";

    String TRAFFIC_USER_TYPE = "across_user_type";

    String ALARM_LEVEL = "alarm_level";//告警级别
    String ALARM_TYPE = "alarm_type";//告警类型
    String ALARM_STATUS = "alarm_status";//告警状态

    String IS_ORDER = "is_order";//是否生成工单
    String IS_FALSE = "is_false";//是否误报

    String ORDER_TYPE = "ORDER_TYPE";//工单类型
    String DEAL_TYPE = "DEAL_TYPE";//处理方式

    String GROUP_TYPE = "group_type";//识别计划模式

    String WIND_SPEED_TYPE="wind_speed_type";//气象站风速

    String DT_CONFIRM="dt_confirm";//web确认

    String PLAT_CONFIRM="plat_confirm";//一体化平台确认

    //人员通行记录-人员类型字典
    String PERSONNEL_ACCESS_PERSONNEL_TYPE = "across_person_type";

    //人员通行记录-进出类型字典
    String PERSONNEL_ACCESS_ACCESS_TYPE = "enter_type";


}
