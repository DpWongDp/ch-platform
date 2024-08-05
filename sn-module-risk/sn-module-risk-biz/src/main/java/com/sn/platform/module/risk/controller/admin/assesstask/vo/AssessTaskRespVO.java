package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 风险评估任务 Response VO")
@Data
@ToString(callSuper = true)
public class AssessTaskRespVO extends AssessTaskBaseVO {

    @Schema(description = "发派人id")
    private Long dispatcherId;

    @Schema(description = "发派人名称")
    private String dispatcherName;

    @Schema(description = "风险范围id")
    private Long rangeId;

    @Schema(description = "风险范围版本")
    private Integer rangeVersion;

    @Schema(description = "风险范围类型(1工艺、作业/岗位;2设备设施;3作业活动)")
    private Integer rangeType;

    @Schema(description = "风险范围名称")
    private String rangeName;

    @Schema(description = "部门ID")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "部门负责人ID")
    private Long deptMasterId;

    @Schema(description = "部门负责人名称")
    private String deptMasterName;

    @Schema(description = "风险评估任务id", example = "24608")
    private Long assessTaskRiskId;

    @Schema(description = "风险评估任务流程id", example = "24608")
    private String assessTaskRiskInstanceId;

    @Schema(description = "风险评估任务流程状态")
    private Integer assessTaskRiskState;

    @Schema(description = "风险对象列表")
    private List<RiskObjectListVO> riskObjectList;

    @Schema(description = "风险清单列表")
    private List<RiskInfoListVO> riskInfoList;

}
