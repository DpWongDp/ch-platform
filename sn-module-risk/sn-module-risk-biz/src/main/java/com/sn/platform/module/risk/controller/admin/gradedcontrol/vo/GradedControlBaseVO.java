package com.sn.platform.module.risk.controller.admin.gradedcontrol.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

/**
 * 风险分级管控 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class GradedControlBaseVO {

    @Schema(description = "风险级别,1重大风险 2较大风险 3一般风险 4低风险")
    private Integer riskLevel;

    @Schema(description = "风险范围id", example = "23093")
    private Long rangeId;

    @Schema(description = "风险范围版本")
    private Integer rangeVersion;

    @Schema(description = "风险范围名称", example = "芋艿")
    private String rangeName;

    @Schema(description = "风险范围类型,1工艺、作业/岗位 2设备设施 3作业活动", example = "1")
    private Integer rangeType;

    @Schema(description = "风险对象id", example = "10029")
    private Long objectId;

    @Schema(description = "风险对象版本")
    private Integer objectVersion;

    @Schema(description = "风险对象名称", example = "李四")
    private String objectName;

    @Schema(description = "管控层级和管控措施,以json字符串存储")
    private Map<String, Object> rawData;

}
