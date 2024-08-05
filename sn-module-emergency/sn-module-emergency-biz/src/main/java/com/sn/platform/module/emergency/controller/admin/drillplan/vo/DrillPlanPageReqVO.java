package com.sn.platform.module.emergency.controller.admin.drillplan.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 应急演练计划管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DrillPlanPageReqVO extends PageParam {

    @Schema(description = "应急演练计划名称", example = "王五")
    private String emergencyDrilName;

    @Schema(description = "演练日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] emergencyDrilTime;

    @Schema(description = "应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案", example = "1")
    private Integer emergencyProposalType;

    @Schema(description = "发布状态(emergency_drill_state)0 停止,1 发布", example = "1")
    private Integer status;

    @Schema(description = "负责部门id", example = "22756")
    private Long departmentId;

    @Schema(description = "负责人id", example = "6802")
    private Long majorPeopleId;

    @Schema(description = "演练项目")
    private String emergencyDrilProject;

    @Schema(description = "演练方式")
    private String emergencyDrilWay;

    @Schema(description = "应急预案id", example = "30302")
    private Long emergencyProposalId;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "演练级别(emergency_dril_type) 0 公司级,1 部门级,2 车间级", example = "1")
    private Integer emergencyDrilType;

    @Schema(description = "演练频率(emergency_drill_frequency_type) 0 每年,1 每月,2 临时", example = "1")
    private Integer emergencyDrilFrequencyType;

    @Schema(description = "演练频率cron表达式")
    private String emergencyDrilCron;

}
