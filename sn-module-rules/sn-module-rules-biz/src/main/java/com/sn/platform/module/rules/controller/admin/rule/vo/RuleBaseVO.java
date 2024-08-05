package com.sn.platform.module.rules.controller.admin.rule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 规则设置 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class RuleBaseVO {
    
    @Schema(description = "规则名称", example = "李四")
    private String name;
    
    @Schema(description = "规则编号")
    private String code;
    
    @Schema(description = "告警规则ID", example = "31824")
    private String alarmTypeId;
    
    @Schema(description = "告警规则名称", example = "王五")
    private String alarmTypeName;
    
    @Schema(description = "规则类型(property/event/service)", example = "1")
    private String type;
    
    @Schema(description = "告警等级(notify/normal/severity/urgency)")
    private String level;
    
    @Schema(description = "规则描述")
    private String description;
    
    @Schema(description = "设备ID", example = "5270")
    private Long deviceId;
    
    @Schema(description = "设备编号")
    private String deviceCode;
    
    @Schema(description = "设备名称")
    private String deviceName;
    
    @Schema(description = "产品id")
    private String productId;

    @Schema(description = "产品名称")
    private String productName;
    
    @Schema(description = "物模型表达式(lt,le,eq,gt,ge,btw,nbtw)")
    private String modelExpress;
    
    @Schema(description = "物模型编码")
    private String modelCode;
    
    @Schema(description = "物模型名称", example = "李四")
    private String modelName;
    
    @Schema(description = "物模型类型(number,bool)", example = "1")
    private String modelType;
    
    @Schema(description = "物模型数值(如果btw/nbtw, 数值使用,隔开)")
    private String modelValue;
    
    @Schema(description = "物模型单位")
    private String modelUnit;
    
    @Schema(description = "执行器ID", example = "16827")
    private Long executorId;
    
    @Schema(description = "执行器名称", example = "张三")
    private String executorName;
    
    @Schema(description = "执行器组件")
    private String executorCmp;
    
    @Schema(description = "执行器类型(device/event)", example = "1")
    private String executorType;
    
    @Schema(description = "是否启用")
    private Integer enabled;
    
}
