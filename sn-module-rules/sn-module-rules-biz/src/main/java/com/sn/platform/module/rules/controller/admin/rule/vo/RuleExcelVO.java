package com.sn.platform.module.rules.controller.admin.rule.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 规则设置 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class RuleExcelVO {
    
    @ExcelProperty("主键ID")
    private String id;
    
    @ExcelProperty("规则名称")
    private String name;
    
    @ExcelProperty("规则编号")
    private String code;
    
    @ExcelProperty("告警规则ID")
    private String alarmTypeId;
    
    @ExcelProperty("告警规则名称")
    private String alarmTypeName;
    
    @ExcelProperty("规则类型(property/event/service)")
    private String type;
    
    @ExcelProperty("告警等级(notify/normal/severity/urgency)")
    private String level;
    
    @ExcelProperty("规则描述")
    private String description;
    
    @ExcelProperty("设备ID")
    private Long deviceId;
    
    @ExcelProperty("设备编号")
    private String deviceCode;
    
    @ExcelProperty("设备名称")
    private String deviceName;
    
    @ExcelProperty("产品id")
    private String productId;
    
    @ExcelProperty("产品名称")
    private String productName;
    
    @ExcelProperty("物模型表达式(lt,le,eq,gt,ge,btw,nbtw)")
    private String modelExpress;
    
    @ExcelProperty("物模型编码")
    private String modelCode;
    
    @ExcelProperty("物模型名称")
    private String modelName;
    
    @ExcelProperty("物模型类型(number,bool)")
    private String modelType;
    
    @ExcelProperty("物模型数值(如果btw/nbtw, 数值使用,隔开)")
    private String modelValue;
    
    @ExcelProperty("物模型单位")
    private String modelUnit;
    
    @ExcelProperty("执行器ID")
    private Long executorId;
    
    @ExcelProperty("执行器名称")
    private String executorName;
    
    @ExcelProperty("执行器组件")
    private String executorCmp;
    
    @ExcelProperty("执行器类型(device/event)")
    private String executorType;
    
    @ExcelProperty("是否启用")
    private Integer enabled;
    
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
