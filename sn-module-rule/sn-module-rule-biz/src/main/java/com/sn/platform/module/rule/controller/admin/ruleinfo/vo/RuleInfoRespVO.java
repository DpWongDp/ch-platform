package com.sn.platform.module.rule.controller.admin.ruleinfo.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 规则 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RuleInfoRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "规则名称")
    @ExcelProperty("规则名称")
    private String name;

    @Schema(description = "规则类型(所有设备product,节选设备device)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("规则类型(所有设备product,节选设备device)")
    private String type;

    @Schema(description = "告警类型(1超规范报警、2故障报警)")
    @ExcelProperty("告警类型(1超规范报警、2故障报警)")
    private Integer alarmType;

    @Schema(description = "规则处理频率(只处理n秒内的第一次)")
    @ExcelProperty("规则处理频率(只处理n秒内的第一次)")
    private Long frequency;

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("产品ID")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long productId;

    @Schema(description = "设备信息(取决于rule_type)")
    @ExcelProperty("设备信息(取决于rule_type)")
    private String devices;

    @Schema(description = "触发条件(同时满足matchAll, 任意任一matchAny)")
    @ExcelProperty("触发条件(同时满足matchAll, 任意任一matchAny)")
    private String triggerType;

    @Schema(description = "触发属性(json数组)")
    @ExcelProperty("触发属性(json数组)")
    private String triggers;

    @Schema(description = "是否自动消警(1是,0否)")
    @ExcelProperty("是否自动消警(1是,0否)")
    private Boolean autoCancel;

    @Schema(description = "规则描述(200字内)")
    @ExcelProperty("规则描述(200字内)")
    private String remarks;

    @Schema(description = "是否启用(1启动,0停用;默认0)")
    @ExcelProperty("是否启用(1启动,0停用;默认0)")
    private Boolean enabled;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;
    
    @Schema(description = "告警级别ID")
    @ExcelProperty("告警级别ID")
    private String levelId;
    
    @Schema(description = "告警级别信息")
    private NoticeLevelRespVO noticeLevelRespVO;
}