package com.sn.platform.module.risk.controller.admin.inspectplan.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 安全检查计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectPlanPageReqVO extends PageParam {

    @Schema(description = "检查计划名称", example = "赵六")
    private String name;

    @Schema(description = "流程实例的编号", example = "6489")
    private String processInstanceId;

    @Schema(description = "检查类型ID(risk_check_type.id)", example = "20295")
    private Long checkTypeId;

    @Schema(description = "检查类型名称(risk_check_type.name)", example = "王五")
    private String checkTypeName;

    @Schema(description = "发起人ID", example = "3838")
    private Long initiatorId;

    @Schema(description = "发起人姓名", example = "赵六")
    private String initiatorName;

    @Schema(description = "发起人部门ID", example = "7283")
    private Long initiatorDeptId;

    @Schema(description = "发起人部门名称", example = "芋艿")
    private String initiatorDeptName;

    @Schema(description = "组长ID", example = "3831")
    private Long leaderId;

    @Schema(description = "组长姓名", example = "芋艿")
    private String leaderName;

    @Schema(description = "检察人员ID", example = "5027")
    private String inspectorId;

    @Schema(description = "检察人员姓名", example = "赵六")
    private String inspectorName;

    @Schema(description = "循环周期", example = "1")
    private Integer periodType;

    @Schema(description = "循环日期")
    private Integer periodDate;

    @Schema(description = "corn表达式")
    private String corn;
    
    @Schema(description = "检查频率(通过循环周期+循环日期进行生成)")
    private String inspectRate;

    @Schema(description = "被检部门ID", example = "21335")
    private Long inspectDeptId;

    @Schema(description = "被检部门名称", example = "赵六")
    private String inspectDeptName;

    @Schema(description = "集合地点")
    private String assemblingPlace;

    @Schema(description = "计划状态")
    private Byte enabled;

    @Schema(description = "描述(200字)")
    private String description;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    
    @Schema(description = "创建人")
    private Long creator;
}
