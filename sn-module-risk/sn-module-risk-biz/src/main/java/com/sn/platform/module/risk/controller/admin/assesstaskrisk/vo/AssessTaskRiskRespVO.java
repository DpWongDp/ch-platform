package com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 风险评估任务-风险清单 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessTaskRiskRespVO extends AssessTaskRiskBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18436")
    private Long id;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "风险对象id")
    private Long objectId;

    @Schema(description = "风险对象版本")
    private Integer objectVersion;

    @Schema(description = "风险对象名称")
    private String objectName;

    @Schema(description = "部门ID")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "部门负责人ID")
    private Long deptMasterId;

    @Schema(description = "部门负责人名称")
    private String deptMasterName;

    @Schema(description = "提交截至时间")
    private LocalDateTime commitTime;

    @Schema(description = "风险评估名称", example = "李四")
    private String name;

    @Schema(description = "应用年度")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime year;

    @Schema(description = "发派人名称")
    private String dispatcherName;

    @Schema(description = "风险范围类型(1工艺、作业/岗位;2设备设施;3作业活动)")
    private Integer rangeType;

    @Schema(description = "风险范围名称")
    private String rangeName;


}
