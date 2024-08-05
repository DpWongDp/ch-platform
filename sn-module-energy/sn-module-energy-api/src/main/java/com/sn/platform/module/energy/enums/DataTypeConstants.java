package com.sn.platform.module.energy.enums;

public interface DataTypeConstants {
    /**
     * 近七天(按天算)
     */
    int BEFORE_ONE_WEEK_BY_DAY = 7;
    /**
     * 近一个月(按天算)
     */
    int BEFORE_ONE_MONTH_BY_DAY = 30;
    /**
     * 近一年(按月算)
     */
    int BEFORE_ONE_YEAR_BY_MONTH = 12;
    /**
     * 开始时间 key
     */
    String KEY_START_TIME = "startTime";
    /**
     * 结束时间 key
     */
    String KEY_END_TIME = "endTime";
    /**
     * 电表
     */
    int ELECTRICITY_METER = 1;
    /**
     * 水表
     */
    int WATER_METERS = 2;

    /**
     * 气表
     */
    int THE_GAS_METER = 3;

    /**
     * 二氧化碳
     */
    String CARBON_GAS_METER = "CARBON_GAS_METER";
    /**
     * 天然气
     */
    String NATURAL_GAS_METER = "NATURAL_GAS_METER";

    /**
     * 氧气
     */
    String OXYGEN_GAS_METER = "OXYGEN_GAS_METER";
    /**
     * 压缩空气
     */
    String COMPRESSED_GAS_METER = "COMPRESSED_GAS_METER";
    /**
     * 水表
     */
    String WATER__METERS = "ZNWS";
    /**
     * 电表
     */
    String ELECTRICITY__METER = "ZNDB";

    /**
     * 充电桩
     */
    String CHARGING_STATION_METER = "ELECTRIC_VEHICLES,ELECTRIC_SCOOTER";

    /**
     * 光伏板
     */
    String PHOTOVOLTAIC_PANELS_METER = "PHOTOVOLTAIC_PANELS_METER";

    /**
     * 逆变器
     */
    String INVERTER = "INVERTER";

    /**
     * 水汇总产品codes
     */
    String WATER_SUMMARY_PRODUCT_CODES = "ZNWS";
    /**
     * 电汇总产品codes
     */
    String ELECT_SUMMARY_PRODUCT_CODES = "ZNDB,ELECTRIC_VEHICLES,ELECTRIC_SCOOTER,PHOTOVOLTAIC_PANELS_METER";
    /**
     * 气汇总产品codes
     */
    String GAS_SUMMARY_PRODUCT_CODES = "COMPRESSED_GAS_METER,OXYGEN_GAS_METER,NATURAL_GAS_METER,CARBON_GAS_METER";


    /**
     * 用能预警编号前缀
     */
    String ENERGY_WARNING="YNYJ";
    /**
     * 产品
     */
    int PRODUCT_TYPE= 1;

    /**
     * 设备
     */
    int DEVICE_TYPE = 2;
    /**
     * 已检验
     */
    int CHECKERD_TYPE= 1;

    /**
     * 未检验
     */
    int NO_CHECKERD_TYPE = 0;
    /**
     * 本年度费用
     */
    int ANNUAL_FEE=4;
    /**
     * 本年度碳排放量
     */
    int CARBON_EMISSIONS=5;
    /**
     * 本年度碳减排放量
     */
    int CARBOM_REDUCTION_EMISSIONS=6;
    /**
     * 能效目标管理-产值
     */
    int ENERGY_OUTPUT_VALUE_TYPE=1;
    /**
     * 能效目标管理-区域
     */
    int ENERGY_REGION_TYPE=2;
    /**
     * 能效目标管理-设备
     */
    int ENERGY_DEVICE_TYPE=3;
    /**
     * 能效管理-能耗
     */
    String ENERGY_CONSUMPTION_TYPE_1="1";
    /**
     * 能效管理-能效
     */
    String ENERGY_CONSUMPTION_TYPE="0";
    /**
     * 能效类型枚举
     */
    String ENERGY_TYPE="energy_type";

    String TREE_NAME = "等效植树";
    String CARBON_RE_EMISSIONS_NAME = "碳减排放量";
    String CARBON_EMISSIONS_NAME = "碳排放量";
    String COAL_NAME = "折标煤";

    /**
     *
     * 反向有功电能
     */
    String RAP = "RAP";

    /**
     *正向有功电能
     */
    String FAP = "FAP";

    /**
     *逆变器发电量
     */
    String WP = "WP";

    /**
     *逆变器功率
     */
    String ELECT = "ELECT";

    /**
     *
     * 充电桩充电时长
     */
    String CH_TIME = "CH_TIME";

    /**
     *
     * 充电桩充电费用
     */
    String CH_FEE = "CH_FEE";

    /**
     *
     * 充电桩充电量
     */
    String CH_CAPACITY = "CH_CAPACITY";
    /**
     *
     * redis电的编号
     */
    String NYXT_DB_DATA = "nyxt_db_data_";


    /**
     * 充电桩系统-基础信息
     */
    String CDZ_JCXX = "CDZ_JCXX";

    /**
     * 光伏系统-基础信息
     *
     */
    String GF_JCXX = "GF_JCXX";

}
