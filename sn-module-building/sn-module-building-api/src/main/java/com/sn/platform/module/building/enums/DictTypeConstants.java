package com.sn.platform.module.building.enums;

/**
 * building 字典类型的枚举类
 *
 * @author ""
 */
public interface DictTypeConstants {
    /**
     * 入库-是
     */
    Integer IS_WAREHOUSE_YES_STATUS = 1;
    /**
     * 入库-否
     */
    Integer IS_WAREHOUSE_NO_STATUS = 0;

    /**
     * 资产使用状态(0:已登记,1:闲置中,2:在用中,3:维修中,4:已报废,5:已报丢)
     */

    /**
     * 已登记
     */
    Integer PROPERTY_USE_LEAVE_STATUS = 0;
    /**
     * 闲置中
     */
    Integer PROPERTY_USE_IN_STATUS = 1;
    /**
     * 在用中
     */
    Integer PROPERTY_USE_INSTALL_STATUS = 2;
    /**
     * 维修中
     */
    Integer PROPERTY_USE_IN_USE_STATUS = 3;
    /**
     * 已报废
     */
    Integer PROPERTY_USE_SCRAPPED_STATUS = 4;
    /**
     * 已报丢
     */
    Integer PROPERTY_USE_LOST_STATUS = 5;

    /**
     * 待采购
     */
    Integer PROPERTY_USE_AWAITING_PURCHASE_STATUS = 6;


    /**
     * 新增
     */
    Integer XZ_STATUS = 0;
    /**
     * 入库
     */
    Integer RK_STATUS = 1;
    /**
     * 出库
     */
    Integer CK_STATUS = 2;
    /**
     * 安装
     */
    Integer AZ_STATUS = 3;
    /**
     * 拆卸
     */
    Integer CX_STATUS = 4;
    /**
     * 领用
     */
    Integer LY_STATUS = 5;
    /**
     * 退库
     */
    Integer TK_STATUS = 6;
    /**
     * 报废
     */
    Integer BF_STATUS = 7;
    /**
     * 报丢
     */
    Integer BD_STATUS = 8;
    /**
     * 转移
     */
    Integer ZY_STATUS = 9;

    /**
     * 日巡
     */
    Integer DAY_STATUS = 4;

    /**
     * 周巡
     */
    Integer WEEK_STATUS = 3;

    /**
     * 是否自动派单(0:未选执行人。1:已选执行人)
     */
    Integer PROPERTY_EXECUTOR_USER_NO_STATUS = 0;
    /**
     * 在用
     */
    Integer PROPERTY_EXECUTOR_USER_YES_STATUS = 1;

    /**
     * 待派单
     */
    Integer DISTRIBUTE_STATUS = 0;
    /**
     * 未开始
     */
    Integer NOT_START_STATUS = 1;
    /**
     * 待处理
     */
    Integer PENDING_PROCESS_STATUS = 2;
    /**
     * 处理中
     */
    Integer PROCESS_PROGRESS_STATUS = 3;
    /**
     * 已暂停
     */
    Integer PAUSED_STATUS = 4;
    /**
     * 正常完成
     */
    Integer COMPLETED_NORMALLY_STATUS = 5;
    /**
     * 超时完成
     */
    Integer TIMEOUT_COMPLETED_STATUS = 6;
    /**
     * 超时未完成
     */
    Integer TIMEOUT_NOT_COMPLETED_STATUS = 7;
    /**
     * 已取消
     */
    Integer CANCELLED_STATUS = 8;


    /**
     * 未处理
     */
    Integer ALARM_HANDLE_NOT_STATUS = 0;
    /**
     * 已处理
     */
    Integer ALARM_HANDLE_STATUS = 1;


    /**
     * 资产入库单类型
     */
    String PROPERTY_STORE_BILL_TYPE = "property_store_bill_type";
    /**
     * 资产出库单类型
     */
    String PROPERTY_OUTBOUND_BILL_TYPE = "property_outbound_bill_type";
    /**
     * 资产安装单类型
     */
    String PROPERTY_INSTALL_BILL_TYPE = "property_install_bill_type";
    /**
     * 资产拆卸单类型
     */
    String PROPERTY_DISASSEMBLE_BILL_TYPE = "property_disassemble_bill_type";
    /**
     * 当前流程 -
     */
    Integer CURRENT_PROCESS_STATUS_NULL = 0;
    /**
     * 当前流程 领用（待审批)
     */
    Integer CURRENT_PROCESS_STATUS_USE_PENDING = 1;
    /**
     * 当前流程 报废（待审批）
     */
    Integer CURRENT_PROCESS_STATUS_SCRAP_PENDING = 2;
    /**
     * 当前流程 报丢（待审批）
     */
    Integer CURRENT_PROCESS_STATUS_LOSS_PENDING = 3;
    /**
     * 当前流程 维修（处理中）
     */
    Integer CURRENT_PROCESS_STATUS_REPAIR_PROCEEDING = 4;
    /**
     * 当前流程 领用（待领用）
     */
    Integer CURRENT_PROCESS_STATUS_USE_PROCEEDING = 5;
    /**
     * 当前流程 采购(待审批)
     */
    Integer CURRENT_PROCESS_STATUS_PURCHASE_PENDING = 6;
    /**
     * 当前流程 借调(审批中)
     */
    Integer CURRENT_PROCESS_STATUS_LEND_PENDING = 7;
    /**
     * 当前流程 借调(待借调)
     */
    Integer CURRENT_PROCESS_STATUS_LEND_PROCEEDING = 8;

    /**
     * 资产轨迹是否展示枚举
     */

    /**
     * 是否展示(0:否)
     */
    Integer IS_NO_DISPLAYED = 0;
    /**
     * 是否展示(1:是)
     */
    Integer IS_YES_DISPLAYED = 1;

    /**
     * 工单流程枚举
     */

    /**
     * 0:待审批
     */
    Integer ORDER_PENDING_STATUS = 0;
    /**
     * 1:审批驳回
     */
    Integer ORDER_REJECT_STATUS = 1;
    /**
     * 2:审批通过(待领用/待借调)
     */
    Integer ORDER_APPROVE_STATUS = 2;
    /**
     * 3：已领用/已借调
     */
    Integer ORDER_FINISHED_STATUS = 3;

    /**
     * 0:同意
     */
    Integer PROCESS_STATUS_0 = 0;
    /**
     * 1:拒绝
     */
    Integer PROCESS_STATUS_1 = 1;
}
