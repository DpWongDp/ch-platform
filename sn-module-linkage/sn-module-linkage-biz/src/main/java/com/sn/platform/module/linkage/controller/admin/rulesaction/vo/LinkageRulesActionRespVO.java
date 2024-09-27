package com.sn.platform.module.linkage.controller.admin.rulesaction.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Schema(description = "管理后台 - 设备联动动作执行 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LinkageRulesActionRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7831")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "配置关系关联id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14891")
    @ExcelProperty("配置关系关联id")
    private String refId;

    @Schema(description = "执行动作数据内容")
    @ExcelProperty("执行动作数据内容")
    private String actionDetail;

    @Schema(description = "属性执行动作的对比符号")
    @ExcelProperty("属性执行动作的对比符号")
    private String attributeActionCompare;

    @Schema(description = "属性执行动作的目标值")
    @ExcelProperty("属性执行动作的目标值")
    private String attributeActionValue;

    @Schema(description = "属性标识符")
    @ExcelProperty("属性标识符")
    private String attributeCode;

    @Schema(description = "属性名称", example = "王五")
    @ExcelProperty("属性名称")
    private String attributeName;

    @Schema(description = "属性类型", example = "2")
    @ExcelProperty("属性类型")
    private String attributeType;

    @Schema(description = "属性描述")
    @ExcelProperty("属性描述")
    private String attributeTypeDescribe;

    @Schema(description = "设备类型", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备类型")
    private String deviceCategory;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "20368")
    @ExcelProperty("设备编码")
    private String deviceId;

    @Schema(description = "设备第三方标识", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备第三方标识")
    private String deviceIdentification;

    @Schema(description = "设备安装位置", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备安装位置")
    private String deviceLocation;

    @Schema(description = "事件执行动作对比符号")
    @ExcelProperty("事件执行动作对比符号")
    private String eventActionCompare;

    @Schema(description = "事件执行动作目标值")
    @ExcelProperty("事件执行动作目标值")
    private String eventActionValue;

    @Schema(description = "事件编码")
    @ExcelProperty("事件编码")
    private String eventCode;

    @Schema(description = "事件描述")
    @ExcelProperty("事件描述")
    private String eventDescribe;

    @Schema(description = "事件名称", example = "王五")
    @ExcelProperty("事件名称")
    private String eventName;

    @Schema(description = "事件类型", example = "2")
    @ExcelProperty("事件类型")
    private String eventParamType;

    @Schema(description = "服务执行动作对比符号")
    @ExcelProperty("服务执行动作对比符号")
    private String serviceActionCompare;

    @Schema(description = "服务执行动作目标值")
    @ExcelProperty("服务执行动作目标值")
    private String serviceActionValue;

    @Schema(description = "服务编码")
    @ExcelProperty("服务编码")
    private String serviceCode;

    @Schema(description = "服务描述")
    @ExcelProperty("服务描述")
    private String serviceDescribe;

    @Schema(description = "服务名称", example = "赵六")
    @ExcelProperty("服务名称")
    private String serviceName;

    @Schema(description = "服务入参类型", example = "2")
    @ExcelProperty("服务入参类型")
    private String serviceParamType;

    @Schema(description = "子系统名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("子系统名称")
    private String subSystemName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private Date createTime;

}