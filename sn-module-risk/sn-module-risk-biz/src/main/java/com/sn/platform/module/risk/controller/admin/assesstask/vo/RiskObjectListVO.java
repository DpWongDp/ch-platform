package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 风险对象列表 VO
 * @author LLD
 * @date 2023/11/3
 */
@Data
public class RiskObjectListVO {

    @Schema(description = "评估任务名称")
    private String name;

    @Schema(description = "应用年度")
    private LocalDateTime year;

    @Schema(description = "风险范围id")
    private Long rangeId;

    @Schema(description = "风险范围版本")
    private Integer rangeVersion;

    @Schema(description = "风险范围名称")
    private String rangeName;

    @Schema(description = "风险范围类型")
    private Integer rangeType;

    @Schema(description = "风险清单id", example = "23987")
    private Long riskId;

    @Schema(description = "风险清单版本")
    private Integer riskVersion;

    @Schema(description = "风险对象名称")
    private String objectName;

    @Schema(description = "部门Id")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "部门负责人Id")
    private Long deptMasterId;

    @Schema(description = "部门负责人名称")
    private String deptMasterName;

    @Schema(description = "发派人id")
    private Long dispatcherId;

    @Schema(description = "发派人名称")
    private String dispatcherName;

    @Schema(description = "流程Id", example = "4967")
    private String instanceId;

    @Schema(description = "流程状态")
    private Integer state;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
