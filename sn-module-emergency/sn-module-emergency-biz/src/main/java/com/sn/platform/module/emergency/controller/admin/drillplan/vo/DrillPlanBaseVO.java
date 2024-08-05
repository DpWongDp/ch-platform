package com.sn.platform.module.emergency.controller.admin.drillplan.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 应急演练计划管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DrillPlanBaseVO {

    @Schema(description = "应急演练计划名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotNull(message = "应急演练计划名称不能为空")
    private String emergencyDrilName;

    @Schema(description = "演练日期")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date emergencyDrilTime;

    @Schema(description = "应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案不能为空")
    private int emergencyProposalType;

    @Schema(description = "发布状态(emergency_drill_state)0 停止,1 发布", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "发布状态(emergency_drill_state)0 停止,1 发布不能为空")
    private int status;

    @Schema(description = "负责部门id", requiredMode = Schema.RequiredMode.REQUIRED, example = "22756")
    @NotNull(message = "负责部门id不能为空")
    private Long departmentId;

    @Schema(description = "负责人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6802")
    @NotNull(message = "负责人id不能为空")
    private Long majorPeopleId;

    @Schema(description = "演练项目")
    private String emergencyDrilProject;

    @Schema(description = "演练方式")
    private String emergencyDrilWay;

    @Schema(description = "应急预案id", requiredMode = Schema.RequiredMode.REQUIRED, example = "30302")
    @NotNull(message = "应急预案id不能为空")
    private Long emergencyProposalId;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "演练级别(emergency_dril_type) 0 公司级,1 部门级,2 车间级", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "演练级别(emergency_dril_type) 0 公司级,1 部门级,2 车间级不能为空")
    private int emergencyDrilType;

    @Schema(description = "演练频率(emergency_drill_frequency_type) 0 每年,1 每月,2 临时", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "演练频率(emergency_drill_frequency_type) 0 每年,1 每月,2 临时不能为空")
    private int emergencyDrilFrequencyType;

    @Schema(description = "演练频率cron表达式")
    private String emergencyDrilCron;
    @Schema(description = "xxl_job对应的任务id", example = "26681")
    private String xxlJobId;
}
