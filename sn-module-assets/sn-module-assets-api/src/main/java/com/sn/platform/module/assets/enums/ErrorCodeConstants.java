package com.sn.platform.module.assets.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * Assets 错误码枚举类
 * <p>
 * Assets 模块，使用 1-018-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== 产品信息 1_018_100_000 ==========
    ErrorCode PRODUCT_NOT_EXISTS = new ErrorCode(1_018_100_001, "产品信息不存在");

    // ========== 设备信息 1_018_200_000 ==========
    ErrorCode DEVICE_NOT_EXISTS = new ErrorCode(1_018_200_001, "设备信息不存在");
    ErrorCode DEVICE_PRODUCT_BLANK = new ErrorCode(1_018_200_004, "设备产品信息物模型不存在");
    ErrorCode EQUIPMENT_NUMBER_ALREADY_EXISTS = new ErrorCode(1_018_200_005, "设备编号已存在！");
    ErrorCode DEVICE_RUN_TIME_NOT_EXISTS = new ErrorCode(1_018_200_006, "设备运行时长记录不存在");
    ErrorCode PENDING_DEVICE_NOT_EXISTS = new ErrorCode(1_018_200_007, "运行时长待定设备不存在");

    // ========== 空间信息 1_018_300_000 ==========
    ErrorCode SPACE_NOT_EXISTS = new ErrorCode(1_018_300_001, "空间信息不存在");

    // ========== 产品分类信息 1_018_400_000 ==========
    ErrorCode PRODUCT_CATEGORY_NOT_EXISTS = new ErrorCode(1_018_400_001, "产品分类信息不存在");

    // ========== 计量工具信息 1_018_500_000 ==========
    ErrorCode METERING_TOOL_NOT_EXISTS = new ErrorCode(1_018_500_000, "计量工具不存在");
    ErrorCode TOOL_ADJUSTING_NOT_EXISTS = new ErrorCode(1_018_500_001, "计量工具校准不存在");
    ErrorCode TOOL_FILE_NOT_EXISTS = new ErrorCode(1_018_500_002, "计量工具设备资料不存在");
    ErrorCode DEVICE_SPACE_RELATION_NOT_EXISTS = new ErrorCode(1_018_500_003, "空间设备关系不存在");

    // ========== 设备物模型历史数据 1_018_600_000 ==========
    ErrorCode DEVICE_MODEL_HIS_NOT_EXISTS = new ErrorCode(1_018_600_000, "设备历史数据关联不存在");

    // ========== 设备告警数据 1_018_700_000 ==========
    ErrorCode EVENT_ALARM_NOT_EXISTS = new ErrorCode(1_018_700_000, "告警记录不存在");
    ErrorCode PRODUCT_PLAN_NOT_EXISTS = new ErrorCode(1_018_700_001, "生产计划不存在");
    ErrorCode EVENT_ALARM_NOT_EXISTS_IN_COLLECTIONS = new ErrorCode(1_018_700_002, "存在未知告警记录");
    ErrorCode EVENT_ALARM_NOT_EXISTS_OR_ERROR_STATUS = new ErrorCode(1_018_700_003, "告警记录不存在或者状态错误");
    
    // ========== 生产设备场景数据 1_018_800_000 ==========
    ErrorCode SCENE_NOT_EXISTS = new ErrorCode(1_018_800_001, "生产设备场景管理不存在");
    ErrorCode SCENE_DEVICE_NOT_EXISTS = new ErrorCode(1_018_800_002, "生产设备场景关联设备管理不存在");
    // ========== 产品信息 1_018_800_000 ==========
    ErrorCode PRODUCT_REPEAT = new ErrorCode(1_018_800_003, "产品编号重复");
    ErrorCode PRODUCT_CATEGORY_REPEAT = new ErrorCode(1_018_800_005, "产品分类编号重复");
    ErrorCode SPACE_REPEAT = new ErrorCode(1_018_800_004, "空间编号重复");
    ErrorCode DEVICE_REPEAT = new ErrorCode(1_018_800_006, "设备编号重复");
    ErrorCode PRODUCT_PARENTS_NOT_NULL = new ErrorCode(1_018_800_007, "该产品为网关子设备，网关父产品不能为空！！");
    ErrorCode SPACE_ID_NOT_EXISTS = new ErrorCode(1_018_800_008, "区域ID不能为空");


    // ========== 产品信息 1_018_900_000 ==========
    ErrorCode DEVICE_RUN_LOGS_NOT_EXISTS = new ErrorCode(1_018_900_001, "设备运行时长日志记录不存在");

    ErrorCode PROCESS_TYPE_LINK_NOT_EXISTS = new ErrorCode(1_019_900_001, "生产工艺映射不存在");

    ErrorCode PROCESS_TYPE_LINK_REPEAT = new ErrorCode(1_019_900_001, "生产工艺映射重复");

    ErrorCode PROCESS_DETAIL_TYPE_NOT_EXISTS = new ErrorCode(1_020_900_001, "生产工艺详细工艺不存在");

    ErrorCode PROCESS_DETAIL_TYPE_REPEAT = new ErrorCode(1_020_900_001, "生产工艺详细工艺重复");

    ErrorCode PROCESS_TYPE_NOT_EXISTS = new ErrorCode(1_021_900_001, "生产工艺类型宏观不存在");

    ErrorCode PROCESS_TYPE_REPEAT = new ErrorCode(1_021_900_001, "生产工艺类型宏观重复");

    ErrorCode QUANTITY_TYPE_NOT_EXISTS = new ErrorCode(1_022_900_001, "物量类型不存在");

    // =================== 设备反控 1_018_100_001 ================
    // 同步操作命令下发失败
    ErrorCode DEVICE_FUNCTION_INVOKE_EXECUTED_EXCEPTION = new ErrorCode(1_018_100_001, "命令执行失败");
    // 同步操作设备调用失败
    ErrorCode DEVICE_FUNCTION_INVOKE_RESPONSE_EXCEPTION = new ErrorCode(1_018_100_002, "设备调用失败");
    // 同步操作设备执行命令超时
    ErrorCode DEVICE_FUNCTION_INVOKE_TIMEOUT_EXCEPTION = new ErrorCode(1_018_100_003, "反控命令超时");
    // 异步命令推送命令到 mqtt 失败
    ErrorCode DEVICE_FUNCTION_INVOKE_EXCEPTION = new ErrorCode(1_018_100_004, "命令下发失败");
}