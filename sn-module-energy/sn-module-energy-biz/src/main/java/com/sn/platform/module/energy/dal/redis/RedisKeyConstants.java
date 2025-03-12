package com.sn.platform.module.energy.dal.redis;

/**
 * Energy Redis Key 枚举类
 * @author LLD
 * @date 2025/3/12
 */
public interface RedisKeyConstants {


    /**
     * 电-能源入库错误计量统计次数
     */
    String ELECTRIC_NEGATIVE_COUNT = "negative_count:electric:";

    /**
     * 水-能源入库错误计量统计次数
     */
    String WATER_NEGATIVE_COUNT = "negative_count:water:";

    /**
     * 气-能源入库错误计量统计次数
     */
    String GAS_NEGATIVE_COUNT = "negative_count:gas:";
}
