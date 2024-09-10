package com.sn.platform.module.assets.dal.redis;

/**
 * Assets Redis Key 枚举类
 * @author LLD
 * @date 2024/3/19
 */
public interface RedisKeyConstants {

    /**
     * 待定设备按编码缓存KEY
     * KEY 格式：pending_device:device_code:{code} VALUE 数据
     */
    String PENDING_DEVICE_BY_CODE = "pending_device:device_code";

    /**
     * 缓存运行时长KEY(在线状态)
     * KEY 格式：run_time_device:online:{deviceCode} VALUE 数据
     */
    String RUN_TIME_DEVICE_ONLINE = "run_time_device:online";

    /**
     * 缓存运行时长KEY(离线状态)
     * KEY 格式：run_time_device:offline:{deviceCode} VALUE 数据
     */
    String RUN_TIME_DEVICE_OFFLINE = "run_time_device:offline";

    /**
     * 缓存运行时长KEY(运行状态)
     * KEY 格式：run_time_device:running:{deviceCode} VALUE 数据
     */
    String RUN_TIME_DEVICE_RUNNING = "run_time_device:running";

    /**
     * 缓存运行时长KEY(故障状态)
     * KEY 格式：run_time_device:fault:{deviceCode} VALUE 数据
     */
    String RUN_TIME_DEVICE_FAULT = "run_time_device:fault";

    /**
     * ES 索引缓存KEY
     */
    String ES_INDIES = "es_indies";
    /**
     * 缓存es设备运行状态KEY
     * KEY 格式：run_logs_device:online:{deviceCode} VALUE 数据
     */
    String RUN_LOGS_DEVICE_ONLINE_TIME = "run_logs_device:online";

    /**
     * 缓存设备在线情况
     * KEY 格式：device_status:device_id:{deviceId} VALUE 设备状态 TIME 过期时间：10min
     */
    String DEVICE_STATUS = "device_status:device_id";

    /**
     * 用于缓存能源设备上报数据KEY
     * 只做记录
     */
    String ENERGY_DEVICE_TIMED = "energy_device_timed:device_id";

}
