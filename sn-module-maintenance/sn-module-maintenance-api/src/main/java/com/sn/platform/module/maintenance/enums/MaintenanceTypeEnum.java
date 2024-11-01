package com.sn.platform.module.maintenance.enums;

import com.sn.platform.framework.common.pojo.PageResult;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备巡检类型
 * @date 2024/11/1
 */
@Getter
@AllArgsConstructor
public enum MaintenanceTypeEnum {

    /**
     * 维保类型-设备保养
     */
    TEMPLATE(1,"保养"),
    /**
     * 维保类型-设备巡检
     */
    PATROL(2,"巡检"),
    /**
     * 维保类型-设备报修
     */
    REPAIR(3,"报修")
    ;

    private final Integer code;

    private final String name;


}
