package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 工单记录管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TemplateOrderBaseVO {

    @Schema(description = "计划id", example = "28976")
    private Long planId;

    @Schema(description = "工单编号")
    private String orderCode;

    @Schema(description = "名称", example = "李四")
    private String name;

    @Schema(description = "保养开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date completeStartTime;

    @Schema(description = "有限时间期限")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date periodEndTime;

    @Schema(description = "巡检完整结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date completeEndTime;

    @Schema(description = "当前处理人id", example = "5795")
    private Long userId;

    @Schema(description = "状态(0:待派单,1:待处理,2:待审核,3:已完成)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态0:待派单,1:待处理,2:待审核,3:已完成")
    private Integer status;

    @Schema(description = "bpm流程编号", example = "16995")
    private String instanceId;

}
