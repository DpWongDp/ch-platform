package com.sn.platform.module.energy.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode STANDARD_NOT_EXISTS = new ErrorCode(1_020_000_001, "基准值配置不存在");
    ErrorCode UNIT_PRICE_NOT_EXISTS = new ErrorCode(1_020_002_001, "能源单价配置不存在");
    ErrorCode UNIT_PRICE_ILLEGAL = new ErrorCode(1_020_002_002, "能源单价配置存在冲突");
    ErrorCode WARNING_CONFIG_NOT_EXISTS = new ErrorCode(1_020_000_003, "用能预警配置不存在");
    ErrorCode WARNING_CONFIG_DEVICE_NOT_EXISTS = new ErrorCode(1_020_000_004, "用能预警配置设备关联不存在");
    ErrorCode WARNING_THRESHOLD_NOT_EXISTS = new ErrorCode(1_020_000_005, "预警阈值不存在");
    ErrorCode CARBON_DATA_CONFIGURATION_NOT_EXISTS = new ErrorCode(1_020_000_006, "碳数据配置关联不存在");
    ErrorCode LOCATION_DEVICE_RELATION_NOT_EXISTS = new ErrorCode(1_020_000_007, "区域用能配置和设备关联不存在");
    ErrorCode DEVICE_DRAWING_NOT_EXISTS = new ErrorCode(1_020_000_009, "电表用能不存在");
    ErrorCode DEVICE_LEVEL_NOT_EXISTS = new ErrorCode(1_020_000_010, "仪表层级配置管理不存在");
    ErrorCode METERING_NOT_EXISTS = new ErrorCode(1_020_000_011, "电表,水表,气表用能不存在");
    ErrorCode ANALYSIS_PROCESS_NOT_EXISTS = new ErrorCode(1_020_000_012, "产品、工艺能耗统计不存在");
    ErrorCode PRODUCT_DEVICE_RELATION_NOT_EXISTS = new ErrorCode(1_020_000_013, "设备用能配置和设备关联不存在");
    ErrorCode UNIT_PRICE_TIME_ILLEGAL = new ErrorCode(1_020_002_014, "能源单价配置存在冲突时间段");
    
    // ========== 碳交易平台 1_020_001_000 ==========
    ErrorCode CARBON_TRADING_PLATFORM_NOT_EXISTS = new ErrorCode(1_020_001_001, "碳交易平台不存在");
    ErrorCode CARBON_TRADING_PLATFORM_BIND_NOT_DEL = new ErrorCode(1_020_001_002, "碳交易平台存在定价绑定无法删除");

    // ========== 碳定价数据 1_020_002_000 ==========
    ErrorCode CARBON_PRICE_DATA_NOT_EXISTS = new ErrorCode(1_020_002_000, "碳定价数据不存在");

    // ========== 碳中和 1_020_003_000 ==========
    ErrorCode CARBON_NEUTRALIZE_NOT_EXISTS = new ErrorCode(1_020_003_000, "碳中和不存在");
    ErrorCode CARBON_TRADING_CODE_EXISTS = new ErrorCode(1_020_003_001, "交易单号已存在");

    // ========== 碳配额 1_020_004_000 ==========
    ErrorCode CARBON_QUOTA_NOT_EXISTS = new ErrorCode(1_020_004_000, "碳配额不存在");
    ErrorCode CARBON_COUNT_TIME_EXISTS = new ErrorCode(1_020_004_001, "碳配额统计时间已存在");

    // ========== 碳中和CCER明细 1_020_005_000 ==========
    ErrorCode CARBON_CCER_DETAIL_NOT_EXISTS = new ErrorCode(1_020_005_000, "碳中和CCER明细不存在");

    // ========== 碳中和CCER 1_020_006_000 ==========
    ErrorCode CARBON_NEUTRALIZE_CCER_NOT_EXISTS = new ErrorCode(1_020_006_000, "碳中和CCER不存在");

    // ========== 碳目标管理 1_020_007_000 ==========
    ErrorCode CARBON_TARGET_NOT_EXISTS = new ErrorCode(1_020_007_000, "碳目标管理不存在");
    ErrorCode CARBON_THIS_YEARS_EXISTS = new ErrorCode(1_020_007_001, "碳目标当前年份已存在");

    // ========== 碳排放管理 1_020_008_000 ==========
    ErrorCode CARBON_LET_OUT_NOT_EXISTS = new ErrorCode(1_020_008_000, "碳排放管理不存在");

    // ========== 碳中和-充电/光伏 1_020_009_000 ==========
    ErrorCode CARBON_NEUTRALIZE_ELECTRICITY_NOT_EXISTS = new ErrorCode(1_020_009_000, "碳中和-充电/光伏不存在");

    // ========== 实际产值 1_020_014_000 ==========
    ErrorCode REAL_BOOK_VALUE_NOT_EXISTS = new ErrorCode(1_020_014_000, "实际产值不存在");

    // ========== 能效目标管理错误code==========
    ErrorCode EFFICIENCY_CONFIG_NOT_EXISTS = new ErrorCode(1_020_020_001, "能效目标管理不存在");

    // ========== 产值录入管理错误code==========
    ErrorCode DIVISION_CONFIG_NOT_EXISTS = new ErrorCode(1_020_021_001, "产值录入管理不存在");
    ErrorCode DIVISION_CONFIG_EXISTS = new ErrorCode(1_020_021_002, "产值录入管理已存在,请勿重复添加.");
    ErrorCode DIVISION_CONFIG_EXIT_EXISTS = new ErrorCode(1_020_021_003, "该区域产值信息已录入，请勿重复添加.");
    
    // ========== 能效目标管理 1_020_022_001 ==========
    ErrorCode TARGET_MANAGE_NOT_EXISTS = new ErrorCode(1_020_022_001, "能效目标管理不存在");
    ErrorCode TARGET_MANAGE_EXISTS = new ErrorCode(1_020_022_002, "能效目标管理已存在,请勿重复添加.");
    ErrorCode TARGET_MANAGE_EXIT_EXISTS = new ErrorCode(1_020_022_003, "能效目标管理已录入,请勿重复添加.");
    
    // ========== 分项用能配置 1_020_023_001 ==========
    ErrorCode SUBITEM_DEVICE_RELATION_NOT_EXISTS = new ErrorCode(1_020_023_001, "分项用能配置不存在");

    // ========== 分项层级配置 1_020_024_001 ==========
    ErrorCode SUBITEM_LEVEL_NOT_EXISTS = new ErrorCode(1_020_024_001, "分项层级配置不存在");

    // ========== 分项层级配置 1_020_025_001 ==========
    ErrorCode METERING_COMPARISON_ILLEGAL_AREA = new ErrorCode(1_020_025_001, "非法区域IDS");
    ErrorCode METERING_DEVICE_ILLEGAL_DEVICE = new ErrorCode(1_020_025_002, "非法设备IDS");
    ErrorCode DEVICE_ID_NOT_EXISTS = new ErrorCode(1_020_025_003, "设备id不存在");
    
    // ========== 能源区域维度 1_020_026_000 ==========
    ErrorCode LOCATION_NOT_EXISTS = new ErrorCode(1_020_026_000, "能源区域维度不存在");
    ErrorCode LOCATION_EXITS_CHILDREN = new ErrorCode(1_020_026_001, "存在存在子能源区域维度，无法删除");
    ErrorCode LOCATION_PARENT_NOT_EXITS = new ErrorCode(1_020_026_002, "父级能源区域维度不存在");
    ErrorCode LOCATION_PARENT_ERROR = new ErrorCode(1_020_026_003, "不能设置自己为父能源区域维度");
    ErrorCode LOCATION_PARENT_ID_DUPLICATE = new ErrorCode(1_020_026_004, "已经存在该父id的能源区域维度");
    ErrorCode LOCATION_PARENT_IS_CHILD = new ErrorCode(1_020_026_005, "不能设置自己的子Location为父Location");
    ErrorCode LOCATION_NAME_DUPLICATE = new ErrorCode(1_020_026_006, "已经存在该区域名称的能源区域维度");
}
