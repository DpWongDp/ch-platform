package com.sn.platform.module.event.dal.redis;

/**
 * @author ZHH
 * @description Event Redis Key 枚举类
 * @date 2024/2/26 13:45
 */
public interface RedisKeyConstants {

    /**
     * 事件插入任务的分布式锁
     * KEY 格式：event_data:lock:%d // 参数来自 DefaultLockKeyBuilder 类
     * VALUE 数据格式：HASH // RLock.class：Redisson 的 Lock 锁，使用 Hash 数据结构
     * 过期时间：不固定
     */
    String EVENT_DATA_LOCK = "event_data:lock:%d";

    /**
     * 事件序号的缓存
     * KEY 格式：event_no:{prefix}
     * VALUE 数据格式：event+“—”+业务id
     */
    String EVENT_NO = "event_no:";

}
