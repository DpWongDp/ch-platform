package com.sn.platform.module.rules.controller.admin.alarmtype.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.rules.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 规则告警类型 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class AlarmTypeExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("规则告警类型")
    private String ruleAlarmType;
    /**
     * 规则告警父级类型
     * 详细参考字典：rules_rule_parent_type
     */
    @ExcelProperty(value = "规则告警父级类型", converter = DictConvert.class)
    @DictFormat(value = DictTypeConstants.rulesParentAlarmType)
    private Integer parentType;

    @ExcelProperty("备注描述")
    private String remarks;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    
}
