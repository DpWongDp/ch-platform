package com.sn.platform.module.maintenance.enums;

/**
 * @author LG
 */
public interface DataTypeConstants {
    /**
     * 资料图纸
     */
    String MAINTENANCE_TOOL_DRAW_TYPE = "0";
    /**
     *所需工具
     */
    String MAINTENANCE_TOOL_TYPE = "1";
    /**
     *所属耗材
     */
    String MAINTENANCE_TOOL_MATERIAL_TYPE = "2";
    /**
     *所属项目
     */
    String MAINTENANCE_TOOL_PROJECT_TYPE = "3";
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
     *  未维保设备状态
     */
    int MAINTENANCE_ORDER_ONTCHECKED_TYPE = 0;
    /**
     * 已维保设备状态
     */
    int MAINTENANCE_CHECKED_TYPE = 1;

    String DEVICE_IMSPECT_TYPE="device_inspect_type";
    String MAINTENANCE_ORFER_TYPE="maintenance_order_type";

    /**
     * 未巡检设备状态
     */
    String MAINTENANCE_DEVICE_ONTCHECKED_STATUS = "未巡检";
    /**
     * 已巡检设备状态
     */
    String MAINTENANCE_DEVICE_CHECKED_STATUS = "已巡检";
    /**
     * 未维保设备状态
     */
    String TEMPLATE_DEVICE_ONTCHECKED_STATUS = "未维保";
    /**
     * 已维保设备状态
     */
    String TEMPLATE_DEVICE_CHECKED_STATUS = "已维保";


}
