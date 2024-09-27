package com.sn.platform.module.linkage.controller.admin.rulesaction.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - 设备联动动作执行新增/修改 Request VO")
@Data
public class LinkageRulesActionSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7831")
    private Long id;

    @Schema(description = "配置关系关联id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14891")
    @NotEmpty(message = "配置关系关联id不能为空")
    private String refId;

    @Schema(description = "执行动作数据内容", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "执行动作数据内容不能为空")
    private String actionDetail;

    @Schema(description = "属性执行动作的对比符号")
    private String attributeActionCompare;

    @Schema(description = "属性执行动作的目标值")
    private String attributeActionValue;

    @Schema(description = "属性标识符")
    private String attributeCode;

    @Schema(description = "属性名称", example = "王五")
    private String attributeName;

    @Schema(description = "属性类型", example = "2")
    private String attributeType;

    @Schema(description = "属性描述")
    private String attributeTypeDescribe;

    @Schema(description = "设备类型", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备类型不能为空")
    private String deviceCategory;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "20368")
    @NotEmpty(message = "设备编码不能为空")
    private String deviceId;

    @Schema(description = "设备第三方标识", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备第三方标识不能为空")
    private String deviceIdentification;

    @Schema(description = "设备安装位置", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备安装位置不能为空")
    private String deviceLocation;

    @Schema(description = "事件执行动作对比符号")
    private String eventActionCompare;

    @Schema(description = "事件执行动作目标值")
    private String eventActionValue;

    @Schema(description = "事件编码")
    private String eventCode;

    @Schema(description = "事件描述")
    private String eventDescribe;

    @Schema(description = "事件名称", example = "王五")
    private String eventName;

    @Schema(description = "事件类型", example = "2")
    private String eventParamType;

    @Schema(description = "服务执行动作对比符号")
    private String serviceActionCompare;

    @Schema(description = "服务执行动作目标值")
    private String serviceActionValue;

    @Schema(description = "服务编码")
    private String serviceCode;

    @Schema(description = "服务描述")
    private String serviceDescribe;

    @Schema(description = "服务名称", example = "赵六")
    private String serviceName;

    @Schema(description = "服务入参类型", example = "2")
    private String serviceParamType;

    @Schema(description = "子系统名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "子系统名称不能为空")
    private String subSystemName;

}