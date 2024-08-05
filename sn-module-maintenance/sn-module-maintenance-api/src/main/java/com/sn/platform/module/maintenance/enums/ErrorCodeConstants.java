package com.sn.platform.module.maintenance.enums;

import com.sn.platform.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode TEMPLATE_NOT_EXISTS = new ErrorCode(1_017_000_001, "保养标准配置不存在");
    ErrorCode TEMPLATE_ITEMS_NOT_EXISTS = new ErrorCode(1_017_000_002, "保养标准关联工具不存在");
    ErrorCode PATROL_STANDARD_NOT_EXISTS = new ErrorCode(1_017_000_004, "巡检标准配置不存在");
    ErrorCode PATROL_STANDARD_ITEMS_NOT_EXISTS = new ErrorCode(1_017_000_005, "巡检标准关联项目不存在");
    ErrorCode TEMPLATE_PLAN_NOT_EXISTS = new ErrorCode(1_017_000_006, "保养计划不存在");
    ErrorCode TEMPLATE_PLAN_DEVICE_NOT_EXISTS = new ErrorCode(1_017_000_007, "保养计划关联设备不存在");
    ErrorCode PATROL_PLAN_NOT_EXISTS = new ErrorCode(1_017_000_008, "巡检计划不存在");
    ErrorCode PATROL_PLAN_DEVICE_NOT_EXISTS = new ErrorCode(1_017_000_009, "巡检关联设备不存在");
    ErrorCode TEMPLATE_ORDER_NOT_EXISTS = new ErrorCode(1_017_000_010, "工单记录管理不存在");
    ErrorCode TEMPLATE_ORDER_DEVICE_NOT_EXISTS = new ErrorCode(1_017_000_011, "工单关联设备管理不存在");
    ErrorCode TEMPLATE_ORDER_DEITEMS_NOT_EXISTS = new ErrorCode(1_017_000_012, "工单关联设备填写管理不存在");
    ErrorCode REPAIR_ORDER_NOT_EXISTS = new ErrorCode(1_017_000_013, "保修工单管理不存在");
    ErrorCode ROTA_TYPE_NOT_EXISTS = new ErrorCode(1_017_000_014, "班次类型管理不存在");
    ErrorCode ROTA_DUTY_NOT_EXISTS = new ErrorCode(1_017_000_015, "值班管理不存在");

    ErrorCode TEMPLATE_ORDER_PROCESS_CREATE_FAILURE=new ErrorCode(1_017_000_016,"创建工作流失败");
    ErrorCode TEMPLATE_ORDER_PROCESS_FAILURE=new ErrorCode(1_017_000_017,"审核工作流异常");
    ErrorCode REPAIR_EVALUATION_NOT_EXISTS = new ErrorCode(1_017_000_018, "报修工单评价管理不存在");

    ErrorCode PATROL_ORDER_NOT_EXISTS = new ErrorCode(1_017_000_019, "巡检工单记录管理不存在");
    ErrorCode PATROL_ORDER_DEVICE_NOT_EXISTS = new ErrorCode(1_017_000_020, "巡检工单关联设备管理不存在");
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
}
