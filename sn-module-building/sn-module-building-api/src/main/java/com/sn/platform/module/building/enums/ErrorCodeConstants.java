package com.sn.platform.module.building.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

/**
 * meeting 错误码枚举类
 * <p>
 * meeting 系统，使用 1-001-000-000 段
 */
public interface ErrorCodeConstants {


    ErrorCode MEETING_NOT_EXISTS = new ErrorCode(1_001_000_001, "会议室信息管理不存在");

    ErrorCode DEVICE_NOT_EXISTS = new ErrorCode(1_001_000_002, "会议室设备绑定关系不存在");

    ErrorCode ORDER_NOT_EXISTS = new ErrorCode(1_001_000_003, "会议室预约不存在");

    ErrorCode ORDER_IS_BOOK = new ErrorCode(1_001_000_004, "该时间段已经有预约了！");

    // ========== 信息发布节目 1_001_001_001 ==========
    ErrorCode METADATA_SHOW_NOT_EXISTS = new ErrorCode(1_001_001_001, "信息发布节目不存在");
    ErrorCode METADATA_SHOW_CREATE_LIST_NOT_NULL = new ErrorCode(1_001_001_002, "信息发布节目列表不能为空");


    // ========== 仓库信息管理 1_001_000_001 ==========
    ErrorCode STORE_CONFIG_NOT_EXISTS = new ErrorCode(1_001_000_001, "仓库信息管理不存在");
    // ========== 资产类型信息管理 1_002_000_001 ==========
    ErrorCode TYPE_CONFIG_NOT_EXISTS = new ErrorCode(1_002_000_001, "资产类型信息管理不存在");
    // ========== RFID信息管理 1_003_000_001 ==========
    ErrorCode RFID_CONFIG_NOT_EXISTS = new ErrorCode(1_003_000_001, "RFID信息管理不存在");
    // ========== 资产品类管理 1_004_000_001 ==========
    ErrorCode RCATEGORY_CONFIG_NOT_EXISTS = new ErrorCode(1_004_000_001, "资产品类管理不存在");
    // ========== 资产标签管理 1_005_000_001 ==========
    ErrorCode LABEL_CONFIG_NOT_EXISTS = new ErrorCode(1_005_000_001, "资产标签管理不存在");
    // ========== 资产台账管理 1_006_000_001 ==========
    ErrorCode ACCOUNT_NOT_EXISTS = new ErrorCode(1_006_000_001, "资产台账管理不存在");
    // ========== 资产入库出库管理 1_007_000_001 ==========
    ErrorCode STORE_BILL_NOT_EXISTS = new ErrorCode(1_007_000_001, "资产入库出库管理不存在");
    // ========== 资产安装拆卸管理 1_008_000_001 ==========
    ErrorCode DETACH_BILL_NOT_EXISTS = new ErrorCode(1_008_000_001, "资产安装拆卸管理不存在");
    // ========== 资产领用退库管理 1_009_000_001 ==========
    ErrorCode USE_BILL_NOT_EXISTS = new ErrorCode(1_009_000_001, "资产领用退库管理不存在");
    // ========== 资产报废报丢转移管理 1_010_000_001 ==========
    ErrorCode SCRAP_BILL_NOT_EXISTS = new ErrorCode(1_010_000_001, "资产报废报丢转移管理不存在");
    // ========== 资产仓库台账信息中间 1_011_000_001 ==========
    ErrorCode STORE_RESOURCE_NOT_EXISTS = new ErrorCode(1_011_000_001, "资产仓库台账信息中间不存在");
    // ========== 资产巡更计划 1_012_000_001 ==========
    ErrorCode PATROL_PLAN_NOT_EXISTS = new ErrorCode(1_012_000_001, "资产巡更计划不存在");
    // ========== 资产巡更计划 1_013_000_001 ==========
    ErrorCode PATROL_ORDER_NOT_EXISTS = new ErrorCode(1_013_000_001, "资产巡更工单不存在");
    // ========== 资产计划设备 1_014_000_001 ==========
    ErrorCode PATROL_PLAN_DEVICE_NOT_EXISTS = new ErrorCode(1_014_000_001, "资产计划设备不存在");
    // ========== 资产计划设备 1_015_000_001 ==========
    ErrorCode PATROL_ORDER_DEVICE_NOT_EXISTS = new ErrorCode(1_015_000_001, "资产计划设备不存在");
    // ========== 资产类型信息管理 1_016_000_001 ==========
    ErrorCode EVENT_ALARM_NOT_EXISTS = new ErrorCode(1_016_000_001, "资产类型信息管理不存在");

    // ========== 盘点计划 1_017_000_001 ==========
    ErrorCode CHECK_PLAN_NOT_EXISTS = new ErrorCode(1_017_000_001, "盘点计划不存在");
    // ========== 盘点计划设备 1_018_000_001 ==========
    ErrorCode CHECK_PLAN_DEVICE_NOT_EXISTS = new ErrorCode(1_018_000_001, "盘点计划设备不存在");
    // ========== 资产盘点工单 1_018_000_001 ==========
    ErrorCode CHECK_ORDER_NOT_EXISTS = new ErrorCode(1_019_000_001, "资产盘点工单不存在");

    ErrorCode CHECK_PLAN_DATA_NOT_EXISTS = new ErrorCode(1_019_000_002, "盘点任务数据异常.请重新选择！");
    ErrorCode CHECK_PLAN_RECOVERY_DATA_NOT_EXISTS = new ErrorCode(1_019_000_002, "仅状态为“已暂停”的任务可批量回复，请再次确认选项");
    ErrorCode CHECK_PLAN_SUSPEND_DATA_NOT_EXISTS = new ErrorCode(1_019_000_002, "仅状态为“处理中”的任务可批量暂停，请再次确认选项");
    // ========== 资产盘点设备 1_020_000_001 ==========
    ErrorCode CHECK_ORDER_DEVICE_NOT_EXISTS = new ErrorCode(1_020_000_001, "资产盘点设备不存在");
    // ========== 盘点告警信息管理 1_021_000_001 ==========
    ErrorCode CHECK_EVENT_ALARM_NOT_EXISTS = new ErrorCode(1_021_000_001, "盘点告警信息管理不存在");


    ErrorCode TEMPLATE_NOT_EXISTS = new ErrorCode(1_017_000_001, "保养标准配置不存在");
    ErrorCode TEMPLATE_ITEMS_NOT_EXISTS = new ErrorCode(1_017_000_002, "保养标准关联工具不存在");
    ErrorCode PATROL_STANDARD_NOT_EXISTS = new ErrorCode(1_017_000_004, "巡检标准配置不存在");
    ErrorCode PATROL_STANDARD_ITEMS_NOT_EXISTS = new ErrorCode(1_017_000_005, "巡检标准关联项目不存在");
    ErrorCode TEMPLATE_PLAN_NOT_EXISTS = new ErrorCode(1_017_000_006, "保养计划不存在");
    ErrorCode TEMPLATE_PLAN_DEVICE_NOT_EXISTS = new ErrorCode(1_017_000_007, "保养计划关联设备不存在");
    ErrorCode TEMPLATE_ORDER_NOT_EXISTS = new ErrorCode(1_017_000_010, "工单记录管理不存在");
    ErrorCode TEMPLATE_ORDER_DEVICE_NOT_EXISTS = new ErrorCode(1_017_000_011, "工单关联设备管理不存在");
    ErrorCode TEMPLATE_ORDER_DEITEMS_NOT_EXISTS = new ErrorCode(1_017_000_012, "工单关联设备填写管理不存在");
    ErrorCode REPAIR_ORDER_NOT_EXISTS = new ErrorCode(1_017_000_013, "保修工单管理不存在");
    ErrorCode ROTA_TYPE_NOT_EXISTS = new ErrorCode(1_017_000_014, "班次类型管理不存在");
    ErrorCode ROTA_DUTY_NOT_EXISTS = new ErrorCode(1_017_000_015, "值班管理不存在");

    ErrorCode TEMPLATE_ORDER_PROCESS_CREATE_FAILURE = new ErrorCode(1_017_000_016, "创建工作流失败");
    ErrorCode TEMPLATE_ORDER_PROCESS_FAILURE = new ErrorCode(1_017_000_017, "审核工作流异常");
    ErrorCode REPAIR_EVALUATION_NOT_EXISTS = new ErrorCode(1_017_000_018, "报修工单评价管理不存在");

    ErrorCode PATROL_ORDER_DEITEMS_NOT_EXISTS = new ErrorCode(1_017_000_021, "巡检工单关联设备填写管理不存在");
    ErrorCode PATROL_DEVICE_STANDARD_NOT_EXISTS = new ErrorCode(1_017_000_022, "巡检设备关联的巡检标准不存在");
    ErrorCode TEMPLATE_DEVICE_STANDARD_NOT_EXISTS = new ErrorCode(1_017_000_023, "保养设备关联的保养标准不存在");
    ErrorCode ROTA_DUTY_TYPE_NOT_EXISTS = new ErrorCode(1_017_000_024, "值班信息已关联班次类型，无法删除");
    ErrorCode ROTA_DUTY_EXISTS = new ErrorCode(1_017_000_025, "该用户的值班信息已存在,请勿重复新增！");

    ErrorCode ROTA_TYPE_EXISTS = new ErrorCode(1_017_000_026, "该班次信息已存在,请勿重复新增！");

    ErrorCode PATROL_STANDARD_CODE_EXISTS = new ErrorCode(1_017_000_027, "巡检标准配置编号已存在,请勿重复新增!");

    ErrorCode TEMPLATE_CODE_EXISTS = new ErrorCode(1_017_000_028, "保养标准配置编号已存在,请勿重复新增!");
    ErrorCode PATROL_DEVICE_TYPE_CODE_EXISTS = new ErrorCode(1_017_000_029, "此设备类型巡检标准配置已存在,请勿重复新增!");

    ErrorCode TEMPLATE_DEVICE_TYPE_EXISTS = new ErrorCode(1_017_000_030, "此设备类型保养标准配置已存在,请勿重复新增!");

    // ========== 资产折旧明细记录 1_017_000_031 ==========
    ErrorCode DEPRECIATION_DETAIL_NOT_EXISTS = new ErrorCode(1_017_001_031, "资产折旧明细记录不存在");

    // ========== 资产折旧处置记录 1_017_000_032 ==========
    ErrorCode DEPRECIATION_RECORD_NOT_EXISTS = new ErrorCode(1_017_002_032, "资产折旧处置记录不存在");

    // ========== 资产折旧方案 1_017_000_033 ==========
    ErrorCode DEPRECIATION_SCHEME_NOT_EXISTS = new ErrorCode(1_017_003_033, "资产折旧方案不存在");

    // ========== 资产归还 1_017_000_033 ==========
    ErrorCode ACCOUNT_BACK_NOT_EXISTS = new ErrorCode(1_017_004_033, "资产归还不存在");

    // ========== 资产借调 1_017_005_033==========
    ErrorCode ACCOUNT_LEND_NOT_EXISTS = new ErrorCode(1_017_005_033, "资产借调不存在");

    // ========== 资产维保 1_017_006_033 ==========
    ErrorCode ACCOUNT_MAINTENANCE_NOT_EXISTS = new ErrorCode(1_017_006_033, "资产维保不存在");
    ErrorCode ACCOUNT_MAINTENANCER_NOT_EXISTS = new ErrorCode(1_017_006_034, "维修人信息不存在");
    ErrorCode ACCOUNT_APPROVER_NOT_EXISTS = new ErrorCode(1_017_006_034, "审核人信息不存在");
    ErrorCode ACCOUNT_MAINTENANCE_OPERATION_UNSUPPORTED = new ErrorCode(1_017_006_035, "当前订单不支持此操作");

}
